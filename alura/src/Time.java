public class Time {
    private String idTeam;
    private String idEspn;
    private String idApiFootball;
    private Integer loved;

    private String nome;
    private String nomeAlternativo;
    private String sigla;
    private Integer anoFundacao;
    private String esporte;
    private String ligaPrincipal;

    public Time() {
    }

    // construtor de conversão
    public Time(TeamDTO dto) {
        this.idTeam = dto.idTeam();
        this.idEspn = dto.idEspn();
        this.idApiFootball = dto.idApiFootball();
        this.loved = dto.loved();
        this.nome = dto.nome();
        this.nomeAlternativo = dto.nomeAlternativo();
        this.sigla = dto.sigla();
        this.anoFundacao = dto.anoFundacao();
        this.esporte = dto.esporte();
        this.ligaPrincipal = dto.ligaPrincipal();
    }

    public String getIdTeam() {
        return idTeam;
    }

    public void setIdTeam(String idTeam) {
        this.idTeam = idTeam;
    }

    public String getIdEspn() {
        return idEspn;
    }

    public void setIdEspn(String idEspn) {
        this.idEspn = idEspn;
    }

    public String getIdApiFootball() {
        return idApiFootball;
    }

    public void setIdApiFootball(String idApiFootball) {
        this.idApiFootball = idApiFootball;
    }

    public Integer getLoved() {
        return loved;
    }

    public void setLoved(Integer loved) {
        this.loved = loved;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getNomeAlternativo() {
        return nomeAlternativo;
    }

    public void setNomeAlternativo(String nomeAlternativo) {
        this.nomeAlternativo = nomeAlternativo;
    }

    public String getSigla() {
        return sigla;
    }

    public void setSigla(String sigla) {
        this.sigla = sigla;
    }

    public Integer getAnoFundacao() {
        return anoFundacao;
    }

    public void setAnoFundacao(Integer anoFundacao) {
        this.anoFundacao = anoFundacao;
    }

    public String getEsporte() {
        return esporte;
    }

    public void setEsporte(String esporte) {
        this.esporte = esporte;
    }

    public String getLigaPrincipal() {
        return ligaPrincipal;
    }

    public void setLigaPrincipal(String ligaPrincipal) {
        this.ligaPrincipal = ligaPrincipal;
    }

    @Override
    public String toString() {
        return "Time{" +
                "idTeam='" + idTeam + '\'' +
                ", idEspn='" + idEspn + '\'' +
                ", idApiFootball='" + idApiFootball + '\'' +
                ", loved=" + loved +
                ", nome='" + nome + '\'' +
                ", nomeAlternativo='" + nomeAlternativo + '\'' +
                ", sigla='" + sigla + '\'' +
                ", anoFundacao=" + anoFundacao +
                ", esporte='" + esporte + '\'' +
                ", ligaPrincipal='" + ligaPrincipal + '\'' +
                '}';
    }
}
