import com.google.gson.Gson;
import com.google.gson.GsonBuilder;

public class GsonObject {
    private final Gson gson = new Gson();
    private final ApiHTTpClient htTpClient = new ApiHTTpClient();


    public Time transforma(String time) {
        try {
            String body = htTpClient.httpClient(time);
            TeamsResponseDTO teamsResponseDTO = gson.fromJson(body,TeamsResponseDTO.class);
            TeamDTO team = teamsResponseDTO.teams().get(0);
            Time time1 = new Time(team);
            return time1;



        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }


}
