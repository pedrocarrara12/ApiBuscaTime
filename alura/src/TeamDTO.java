import com.google.gson.annotations.SerializedName;

public record TeamDTO(

        @SerializedName("idTeam")
        String idTeam,

        @SerializedName("idESPN")
        String idEspn,

        @SerializedName("idAPIfootball")
        String idApiFootball,

        @SerializedName("intLoved")
        Integer loved,

        @SerializedName("strTeam")
        String nome,

        @SerializedName("strTeamAlternate")
        String nomeAlternativo,

        @SerializedName("strTeamShort")
        String sigla,

        @SerializedName("intFormedYear")
        Integer anoFundacao,

        @SerializedName("strSport")
        String esporte,

        @SerializedName("strLeague")
        String ligaPrincipal
) {}





