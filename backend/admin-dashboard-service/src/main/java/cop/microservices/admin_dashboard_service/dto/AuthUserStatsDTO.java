package cop.microservices.admin_dashboard_service.dto;

public class AuthUserStatsDTO {

    private long totalUsers;
    private long activeUsers;

    public AuthUserStatsDTO() {}
    
    

    public AuthUserStatsDTO(long totalUsers, long activeUsers) {
		this.totalUsers = totalUsers;
		this.activeUsers = activeUsers;
	}



	public long getTotalUsers() { return totalUsers; }
    public void setTotalUsers(long totalUsers) { this.totalUsers = totalUsers; }

    public long getActiveUsers() { return activeUsers; }
    public void setActiveUsers(long activeUsers) { this.activeUsers = activeUsers; }
}
