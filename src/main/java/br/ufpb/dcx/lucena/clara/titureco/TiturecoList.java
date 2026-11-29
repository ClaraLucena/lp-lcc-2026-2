
package br.ufpb.dcx.lucena.clara.titureco;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

public class TiturecoList implements TiturecoInterface {

    private List<AtrativoTuristico> atrativos;

    public TiturecoList() {
        this.atrativos = new ArrayList<>();
    }

    @Override
    public boolean cadastrarAtrativo(AtrativoTuristico atrativo) {
        if (atrativo == null || atrativos.contains(atrativo)) {
            return false;
        }

        return atrativos.add(atrativo);
    }

    @Override
    public boolean apagarAtrativo(String nomeAtrativo,
                                  String cidade, String estado) {

        for (AtrativoTuristico atrativo : atrativos) {

            if (Objects.equals(atrativo.getNome(), nomeAtrativo)
                    && Objects.equals(atrativo.getCidade(), cidade)
                    && Objects.equals(atrativo.getEstado(), estado)) {

                atrativos.remove(atrativo);
                return true;
            }
        }

        return false;
    }

    @Override
    public List<AtrativoTuristico> getAtrativos() {
        return new ArrayList<>(atrativos);
    }

    @Override
    public List<AtrativoTuristico> pesquisaAtrativosDaCidade(
            String cidade, String estado) {

        List<AtrativoTuristico> encontrados = new ArrayList<>();

        for (AtrativoTuristico atrativo : atrativos) {

            if (Objects.equals(atrativo.getCidade(), cidade)
                    && Objects.equals(atrativo.getEstado(), estado)) {

                encontrados.add(atrativo);
            }
        }

        return encontrados;
    }
}
