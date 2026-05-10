package com.example.myqrcodegenerator.logic;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;

import com.github.alexzhirkevich.customqrgenerator.QrCodeGenerator;
import com.github.alexzhirkevich.customqrgenerator.QrCodeGeneratorKt;
import com.github.alexzhirkevich.customqrgenerator.QrData;
import com.github.alexzhirkevich.customqrgenerator.ThreadPolicy;
import com.github.alexzhirkevich.customqrgenerator.vector.QrVectorOptions;
import com.github.alexzhirkevich.customqrgenerator.vector.style.QrVectorBallShape;
import com.github.alexzhirkevich.customqrgenerator.vector.style.QrVectorColor;
import com.github.alexzhirkevich.customqrgenerator.vector.style.QrVectorColors;
import com.github.alexzhirkevich.customqrgenerator.vector.style.QrVectorFrameShape;
import com.github.alexzhirkevich.customqrgenerator.vector.style.QrVectorLogo;
import com.github.alexzhirkevich.customqrgenerator.vector.style.QrVectorPixelShape;
import com.github.alexzhirkevich.customqrgenerator.vector.style.QrVectorShapes;

public class QrGeneratorManager {

    public static Drawable generateQrDrawable(Context context, String content, int color, Drawable logo) {
        QrData data = new QrData.Text(content);

        QrVectorColors colors = new QrVectorColors.Builder()
                .setDark(new QrVectorColor.Solid(color))
                .build();

        QrVectorShapes shapes = new QrVectorShapes.Builder()
                .setDarkPixel(new QrVectorPixelShape.RoundCorners(0.5f))
                .setFrame(new QrVectorFrameShape.RoundCorners(0.25f, true, true, true, true, true, true))
                .setBall(new QrVectorBallShape.RoundCorners(0.25f, true, true, true, true))
                .build();

        QrVectorOptions.Builder optionsBuilder = new QrVectorOptions.Builder()
                .setColors(colors)
                .setShapes(shapes);

        if (logo != null) {
            QrVectorLogo qrLogo = new QrVectorLogo.Builder()
                    .setDrawable(logo)
                    .setSize(0.2f)
                    .build();
            optionsBuilder.setLogo(qrLogo);
        }

        QrCodeGenerator generator = QrCodeGeneratorKt.QrCodeGenerator(context, ThreadPolicy.SingleThread.INSTANCE);
        return generator.generateQrCode(data, optionsBuilder.build());
    }

    public static Bitmap drawableToBitmap(Drawable drawable, int size) {
        Bitmap bitmap = Bitmap.createBitmap(size, size, Bitmap.Config.ARGB_8888);
        Canvas canvas = new Canvas(bitmap);
        drawable.setBounds(0, 0, canvas.getWidth(), canvas.getHeight());
        drawable.draw(canvas);
        return bitmap;
    }
}
