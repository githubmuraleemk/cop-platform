package cop.microservices.cop_auth_service.dto;

public class UsersStatsResponse {
	
	private long totalUsers;
	private long activeUsers;
	
	public UsersStatsResponse(long totalUsers, long activeUsers) {
		this.totalUsers = totalUsers;
		this.activeUsers = activeUsers;
		
	}
	
	public long getTotalUsers() { return totalUsers; }
	public long getActiveUsers() { return activeUsers; }
			

}
