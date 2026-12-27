package w3;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;

/* loaded from: classes.dex */
public final class K {

    /* renamed from: a, reason: collision with root package name */
    public final Path f24597a;

    /* renamed from: b, reason: collision with root package name */
    public final Bitmap f24598b;

    /* renamed from: c, reason: collision with root package name */
    public final byte[] f24599c;

    public K(int i6, float f6, int i7) {
        float max = Math.max(0.0f, ((Math.min(i6, i7) * 0.5f) * M.f24623T) - f6);
        Path path = new Path();
        m3.w.b(path, f6, f6, Math.max(f6, i6 - f6), Math.max(f6, i7 - f6), max, max);
        this.f24597a = path;
        Bitmap createBitmap = Bitmap.createBitmap(i6, i7, Bitmap.Config.ARGB_8888);
        Canvas canvas = new Canvas(createBitmap);
        J4.b bVar = M.f24608E;
        Paint paint = (Paint) bVar.get();
        if (paint == null) {
            paint = new Paint(1);
            paint.setStyle(Paint.Style.FILL);
            bVar.set(paint);
        }
        paint.setColor(-1);
        paint.setAlpha(255);
        canvas.drawPath(path, paint);
        canvas.setBitmap(null);
        this.f24598b = createBitmap;
        int i8 = i6 * i7;
        int[] M5 = M.M(i8);
        createBitmap.getPixels(M5, 0, i6, 0, 0, i6, i7);
        byte[] bArr = new byte[i8];
        for (int i9 = 0; i9 < i8; i9++) {
            bArr[i9] = (byte) (M5[i9] >>> 24);
        }
        this.f24599c = bArr;
    }
}
