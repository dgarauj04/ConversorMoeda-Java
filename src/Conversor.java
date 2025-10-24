import com.google.gson.JsonObject;
import com.google.gson.JsonParser;

public class Conversor {
    public double extrairTaxa(String jsonResposta, String moedaAlvo) {
        try {
            JsonObject jsonObject = JsonParser.parseString(jsonResposta).getAsJsonObject();

            JsonObject rates = jsonObject.getAsJsonObject("conversion_rates");

            if (rates.has(moedaAlvo)) {
                return rates.get(moedaAlvo).getAsDouble();
            } else {
                throw new IllegalArgumentException("Moeda alvo '" + moedaAlvo + "' não encontrada na resposta da API.");
            }
        } catch (Exception e) {
            throw new RuntimeException("Erro ao analisar o JSON: " + e.getMessage());
        }
    }

    public double calcularConversao(double valor, double taxa) {
        return valor * taxa;
    }
}