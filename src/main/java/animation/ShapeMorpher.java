package animation;

public class ShapeMorpher {
    public static double lerp(double start, double end, double progress){
        return start + (end - start) * progress;
    }
    public static double[] interpolate(double[] start, double[] end, double progress){
        if(start.length != end.length) {throw new IllegalArgumentException(
                "Shapes must have the same number of coordinates"
        );}

        double[] interpolates = new double[start.length];

        for(int i = 0; i < start.length;i++){
            double lerp = lerp(start[i], end[i],progress);
            interpolates[i] = lerp;
        }

        return interpolates;
    }

    public static String toSVGPath(double[] coordinates){
        if (coordinates.length < 8 || (coordinates.length - 2) % 6 != 0) {
            throw new IllegalArgumentException(
                    "Invalid cubic Bezier coordinates"
            );
        }
        StringBuilder path = new StringBuilder();
        path.append("M ").append(coordinates[0]).append(" ").append(coordinates[1]).append(" ");

        for(int i = 2; i < coordinates.length; i += 6){
            path.append("C ");

            for(int j = 0; j < 6; j++){
                path.append(coordinates[i + j]).append(" ");
            }
        }
        path.append("Z ");
        return path.toString();
    }

}
