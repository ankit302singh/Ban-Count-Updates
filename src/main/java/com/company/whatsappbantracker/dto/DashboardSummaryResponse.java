package com.company.whatsappbantracker.dto;

public class DashboardSummaryResponse {

    private Long totalNumbers;

    private Long riskNumbers;

    private Long permanentBannedNumbers;

    private Long totalHistoryRecords;
    
    private Long activeCount;

    private Long riskCount;

    private Long banCount;

    private Long unbanCount;

    private Long permanentBannedCount;


    public Long getActiveCount() {
		return activeCount;
	}

	public void setActiveCount(Long activeCount) {
		this.activeCount = activeCount;
	}

	public Long getRiskCount() {
		return riskCount;
	}

	public void setRiskCount(Long riskCount) {
		this.riskCount = riskCount;
	}

	public Long getBanCount() {
		return banCount;
	}

	public void setBanCount(Long banCount) {
		this.banCount = banCount;
	}

	public Long getUnbanCount() {
		return unbanCount;
	}

	public void setUnbanCount(Long unbanCount) {
		this.unbanCount = unbanCount;
	}

	public Long getPermanentBannedCount() {
		return permanentBannedCount;
	}

	public void setPermanentBannedCount(Long permanentBannedCount) {
		this.permanentBannedCount = permanentBannedCount;
	}

	public Long getTotalNumbers() {
        return totalNumbers;
    }

    public void setTotalNumbers(Long totalNumbers) {
        this.totalNumbers = totalNumbers;
    }

    public Long getRiskNumbers() {
        return riskNumbers;
    }

    public void setRiskNumbers(Long riskNumbers) {
        this.riskNumbers = riskNumbers;
    }

    public Long getPermanentBannedNumbers() {
        return permanentBannedNumbers;
    }

    public void setPermanentBannedNumbers(Long permanentBannedNumbers) {
        this.permanentBannedNumbers = permanentBannedNumbers;
    }

    public Long getTotalHistoryRecords() {
        return totalHistoryRecords;
    }

    public void setTotalHistoryRecords(Long totalHistoryRecords) {
        this.totalHistoryRecords = totalHistoryRecords;
    }
}