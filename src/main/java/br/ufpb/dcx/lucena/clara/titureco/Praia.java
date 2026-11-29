package br.ufpb.dcx.lucena.clara.titureco;

public class Praia extends AtrativoTuristico{

    private boolean propriaParaBanho;
    private boolean perigoTubarao;
    private String tipoOrla;

    public static final String TIPO_PISCINAS_NATURAIS = "Piscinas Naturais";
    public static final String TIPO_ONDAS_FORTES = "Ondas Fortes";
    public static final String TIPO_ONDAS_MEDIAS = "Ondas Médias";

    public Praia(String nome, double latitude, double longitude, String comoChegar, String cidade, String estado,
            boolean propriaParaBanho, boolean perigoTubarao, String tipoOrla) {
        super(nome, latitude, longitude, comoChegar, cidade, estado);
        this.propriaParaBanho = propriaParaBanho;
        this.perigoTubarao = perigoTubarao;
        this.tipoOrla = tipoOrla;
    }

    public Praia() {

    }

    // TODO: Implemente os métodos do diagrama

}
