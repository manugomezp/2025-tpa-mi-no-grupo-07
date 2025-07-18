package org.Agregador.helpers.IgualdadDeHechos;


import org.Agregador.models.entities.Coleccion.Hecho;

import org.springframework.stereotype.Component;

@Component
public class ComparadorSemanticoDeHechos {

    private final BertEmbedder embedder;
    private final double umbral = 0.85; //SUJETO A MODIFICACION EL UMBRAL

    public ComparadorSemanticoDeHechos(BertEmbedder embedder) {
        this.embedder = embedder;
    }

    public boolean sonEquivalentes(Hecho h1, Hecho h2) throws Exception {
        String texto1 = h1.getTitulo() + " " + h1.getDescripcion();
        String texto2 = h2.getTitulo() + " " + h2.getDescripcion();

        float[] emb1 = embedder.embed(texto1);
        float[] emb2 = embedder.embed(texto2);

        double similitud = embedder.cosineSimilarity(emb1, emb2);
        return similitud >= umbral;
    }
}


