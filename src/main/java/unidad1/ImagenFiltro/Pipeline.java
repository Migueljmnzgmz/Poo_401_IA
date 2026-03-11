package unidad1.ImagenFiltro;

import java.util.ArrayList;
import java.util.List;

public class Pipeline {
    //Lista polimorfica que acepta cualquier tipo de filtro
    List<FiltroImagen> pipeline = new ArrayList<>();

    pipeline.add(new ReductorDeRuido());
    pipeline.add(new DetectorDeBordes());

    //El motor de ejecucion no sabe que filtro es, solo saben que todos "procesan"
    for(FiltroImagen f : pipeline) {
    f.procesar(ImagenOriginal)}
}