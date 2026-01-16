/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package huan.insurance.core;

/**
 *
 * @author HP
 */

public class InsuranceClaim {
    // 1. Encapsulation: Dùng private cho các biến
    private String claimId;
    private double amount;
    private String claimStatus;

    // 2. Tránh Magic Number
    private static final double PAYOUT_RATE = 0.85;

    // --- CONSTRUCTOR ---
    public InsuranceClaim(String id, double claimAmount) {
        // Validation 1: Check ID không được null hoặc rỗng (Yêu cầu nâng cao)
        if (id == null || id.isEmpty()) {
            throw new IllegalArgumentException("Claim ID cannot be null or empty");
        }

        // Validation 2: Số tiền không được âm (Sửa lỗi logic)
        if (claimAmount <= 0) {
            throw new IllegalArgumentException("Claim amount must be positive.");
        }

        this.claimId = id;
        this.amount = claimAmount;
        this.claimStatus = "Pending"; // Gán trạng thái mặc định
    }

    // --- PROCESS CLAIM ---
    public boolean processClaim(String statusUpdate) {
        // Check null input cho status
        if (statusUpdate == null) {
            throw new IllegalArgumentException("Status cannot be null");
        }

        // Sửa lỗi: Dùng .equals thay vì ==
        if ("Pending".equals(this.claimStatus)) {
            this.claimStatus = statusUpdate;
            return true;
        }
        return false;
    }

    // --- CALCULATE PAYOUT ---
    public double calculatePayout() {
        if ("Approved".equals(this.claimStatus)) {
            return amount * PAYOUT_RATE;
        } else {
            return 0;
        }
    }

    // --- UPDATE AMOUNT ---
    public void updateClaimAmount(double newAmount) {
        // Validation: Số tiền mới cũng phải dương
        if (newAmount <= 0) {
            throw new IllegalArgumentException("New amount must be positive.");
        }
        this.amount = newAmount;
    }

    // --- GETTERS ---
    public String getClaimId() { return claimId; }
    public double getAmount() { return amount; }
    public String getClaimStatus() { return claimStatus; }

    // --- TO STRING ---
    @Override
    public String toString() {
        return "InsuranceClaim{" +
                "claimId='" + claimId + '\'' +
                ", amount=" + amount +
                ", claimStatus='" + claimStatus + '\'' +
                '}';
    }
}