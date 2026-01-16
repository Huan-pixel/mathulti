package huan.mathulti.core;



/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author HP
 */
import huan.insurance.core.InsuranceClaim;
import org.junit.jupiter.api.*;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

import static org.junit.jupiter.api.Assertions.*;

public class InsuranceClaimTest {

    private InsuranceClaim claim;

    // Chạy trước mỗi test: Khởi tạo đối tượng mẫu [cite: 22, 23, 24]
    @BeforeEach
    void setUp() {
        claim = new InsuranceClaim("C001", 1000.0);
    }

    // Test 1: Kiểm tra Constructor hoạt động đúng [cite: 29]
    @Test
    @DisplayName("Constructor initializes correctly")
    void testConstructorInitializesValues() {
        assertEquals("C001", claim.getClaimId());
        assertEquals(1000.0, claim.getAmount());
        assertEquals("Pending", claim.getClaimStatus());
    }

    // Test 2: Kiểm tra Constructor ném lỗi khi số tiền âm [cite: 37]
    @Test
    @DisplayName("Constructor throws exception for invalid amount")
    void testConstructorInvalidAmount() {
        assertThrows(IllegalArgumentException.class, () -> new InsuranceClaim("C002", -500));
    }

    // Test 3: Kiểm tra cập nhật trạng thái khi đang Pending [cite: 43]
    @Test
    @DisplayName("processClaim updates status if Pending")
    void testProcessClaimWhenPending() {
        boolean result = claim.processClaim("Approved");
        assertTrue(result);
        assertEquals("Approved", claim.getClaimStatus());
    }

    // Test 4: Kiểm tra tính toán chi trả (Payout) [cite: 60]
    @Test
    @DisplayName("calculatePayout returns correct amount when Approved")
    void testCalculatePayoutApproved() {
        claim.processClaim("Approved");
        // 1000 * 0.85 = 850.0. Tham số 0.001 là độ lệch cho phép (delta) khi so sánh số thực
        assertEquals(850.0, claim.calculatePayout(), 0.001);
    }

    // Test 5: Parameterized Test (Test nhiều trường hợp dữ liệu)
    @ParameterizedTest
    @CsvSource({
        "Approved, 850.0",
        "Rejected, 0",
        "Pending, 0"
    })
    @DisplayName("Parameterized Test - calculatePayout for various statuses")
    void testCalculatePayoutVariousStatuses(String status, double expectedPayout) {
        claim.processClaim(status);
        assertEquals(expectedPayout, claim.calculatePayout(), 0.001);
    }
    
    // Test 6: Kiểm tra định dạng toString
    @Test
    @DisplayName("toString returns expected format")
    void testToStringFormat() {
        String output = claim.toString();
        assertTrue(output.contains("InsuranceClaim"));
        assertTrue(output.contains("claimId='C001'"));
    }
    
    // Test ngoại lệ: ID bị null
    @Test
    @DisplayName("Constructor throws exception for null claim ID") // 
    void testConstructorNullClaimId() {
        // assertThrows kiểm tra xem đoạn code có ném ra lỗi mong muốn không
        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            new InsuranceClaim(null, 1000.0);
        });
        assertEquals("Claim ID cannot be null or empty", exception.getMessage());
    }

    // Test ngoại lệ: Số tiền âm
    @Test
    @DisplayName("Constructor throws exception for negative amount")
    void testConstructorNegativeAmount() {
        assertThrows(IllegalArgumentException.class, () -> {
            new InsuranceClaim("C002", -500.0);
        });
    }

    // Test ngoại lệ: Update số tiền âm
    @Test
    @DisplayName("updateClaimAmount throws exception for negative amount")
    void testUpdateClaimAmountNegative() {
        assertThrows(IllegalArgumentException.class, () -> {
            claim.updateClaimAmount(-100.0);
        });
    }
}
