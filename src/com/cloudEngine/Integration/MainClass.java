package com.cloudEngine.Integration;

public class MainClass {
	
//private static final String ACCESS_TOKEN = "sl.u.AGBh7vWeEEpslMlqzY1NPHY7c2Vf9kTKwaSIas5ZMfmZLEPSlUOJenIR7s4xYi0JeSn7ogyZau_FxyY42s_a549jE2J6X90M-oN8a_5VYpPGPbfrsAl22ZMhfNpdpORGXmkGRKMxoK0GLgzMKf6nT1ba_kfKGPQfDuz3NSQhES8nHefpAyAlAGEty6zGtta4QpiMkiYpQuTYuWAro3b5jHgPslmcd4Mvip_XoVMbRi2qVO4OqPWW4bt-67yV_rBQrkn09AdEZfoP3TgKmBwE8Lu71nVMb2VyIA4oYDR2JaZDjbVnDh5BUEIrBeMXvDaEB7KwbOVYaXCR08HUzep98pUGEQks1uO15Wl9WEPE0DKF6JNYEcsVGxwcgq9bQT9rXUL3zk-WjUrIQ8g7HZBgCDj_jGandCIbT41nszf8DKsXVfN-eh3O-PAokLPMAYNz7Pa7Au1eg74tY6pR5CdLSFBZ0WfGThOwF1R_wuDkY9iqv4C0LFwmy7BjiKkopA7ltqbi81sK99Jo2iU6Z541PEfZZcnIwAaGttBVKO4uJlOau8XT35L3Z69FEg8GS-nnZZTtarAa1vCo7gypDP8Z0rkjDVMl-Wl6_qq14AhuLl1di5eDwNIWqxFY84QSkt5kCMTTqULVhKcD6pWDeim9Uv2lDTN2wwDxqwBz6Ydw4GjEG3zLOeVyTp8urmRhFSbXlwdsO0fH7BJaFW000AP7riYfzWpchN56zJiiCOaQocd3ecv9yrhuflAq7QWRU3yroS0H0bA2LkZ8uRQ1eAHhAjzCzd0C63_tt7KFyij58s3FcSHsKOFbs24AAy2Zk0HAJ63nUosQBEW8zM2UEAvi2QMkZL8iWupwJ5BWt1GvhGqS4xLePgSupotRzfiP_SZR2QSNEncR2pTGLVe25CSApp-zji7z5W-vmSJE2LUZSAGy8jPe17ocbK403WQUV1nqkhfKUQRWaV4N0ftawCkbHfTqJWXh9uv6ntcHEsoqKGPvJz5-Z5QOWXPW_mYeYdQID22gCZw83V0WfZD4edz7WuQOXnMRj_SFyrskRi0ezD6vbtw-BiuSfhKT7fxOtlK8jluZz5vLgnA2aF3iZqChY-wzXtFRH8A4tt8ZqBggXYeL3A";
private static final String url = "https://api.dropboxapi.com/2/team/get_info";


private static  String CLIENT_ID = "b1eyw4hnmevcf5j";
private static  String CLIENT_SECRET = "krscede9v3ms90l";
private static  String REDIRECT_URI = "https://oauth.pstmn.io/v1/callback";
private static  String AUTHORIZATION_CODE = "xyoYueh56s0AAAAAAAAAY935SoF1AlvB_rjADxf2kxo";

	public static void main(String[] args) {
	        try {
	        	AcessToken At = new AcessToken();
	        	String ACCESS_TOKEN = At.fetchAccessToken(CLIENT_ID, CLIENT_SECRET, REDIRECT_URI, AUTHORIZATION_CODE);
	        	FetchTeamInfo FTI = new FetchTeamInfo();
	        String output = FTI.fetchTeamInfo(ACCESS_TOKEN,url);   
	        	
	        	System.out.println("Team Info: "+output);

	        } catch (Exception e) {
	            e.printStackTrace();
	        }
	    }

}
