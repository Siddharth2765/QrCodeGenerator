package com.example.myqrcodegenerator.logic;

import android.graphics.Path;
import android.graphics.PointF;
import androidx.graphics.path.PathIterator;
import androidx.graphics.path.PathSegment;

public class SvgExportUtils {

    public static String pathToSvgPathData(Path path) {
        StringBuilder sb = new StringBuilder();
        PathIterator iterator = new PathIterator(path, PathIterator.ConicEvaluation.AsQuadratics, 0.25f);

        while (iterator.hasNext()) {
            PathSegment segment = iterator.next();
            PointF[] points = segment.getPoints();
            switch (segment.getType()) {
                case Move:
                    sb.append("M ").append(points[0].x).append(" ").append(points[0].y).append(" ");
                    break;
                case Line:
                    // Line segment has 2 points: start and end
                    sb.append("L ").append(points[1].x).append(" ").append(points[1].y).append(" ");
                    break;
                case Quadratic:
                    // Quadratic has 3 points: start, control, end
                    sb.append("Q ").append(points[1].x).append(" ").append(points[1].y).append(" ")
                            .append(points[2].x).append(" ").append(points[2].y).append(" ");
                    break;
                case Cubic:
                    // Cubic has 4 points: start, c1, c2, end
                    sb.append("C ").append(points[1].x).append(" ").append(points[1].y).append(" ")
                            .append(points[2].x).append(" ").append(points[2].y).append(" ")
                            .append(points[3].x).append(" ").append(points[3].y).append(" ");
                    break;
                case Close:
                    sb.append("Z ");
                    break;
            }
        }
        return sb.toString().trim();
    }

    public static String generateFullSvg(String pathData, int width, int height, String colorHex) {
        return "<?xml version=\"1.0\" encoding=\"UTF-8\" standalone=\"no\"?>\n" +
                "<svg width=\"" + width + "\" height=\"" + height + "\" viewBox=\"0 0 " + width + " " + height + "\" xmlns=\"http://www.w3.org/2000/svg\">\n" +
                "  <path d=\"" + pathData + "\" fill=\"" + colorHex + "\"/>\n" +
                "</svg>";
    }
}
