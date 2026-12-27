package com.luutinhit.wallpaper.livewallpaper;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.DashPathEffect;
import android.graphics.Paint;
import android.graphics.Path;
import android.util.AttributeSet;
import android.view.View;
import g2.g;

/* loaded from: classes.dex */
public class Cube extends View {

    /* renamed from: k, reason: collision with root package name */
    public final Paint f20747k;

    /* renamed from: l, reason: collision with root package name */
    public final Paint f20748l;

    /* renamed from: m, reason: collision with root package name */
    public final a[] f20749m;

    /* renamed from: n, reason: collision with root package name */
    public final g[] f20750n;

    /* renamed from: o, reason: collision with root package name */
    public final Path f20751o;

    /* renamed from: p, reason: collision with root package name */
    public final Path f20752p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public Cube(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        int i6 = 19;
        Paint paint = new Paint();
        this.f20747k = paint;
        Paint paint2 = new Paint();
        this.f20748l = paint2;
        this.f20751o = new Path();
        this.f20752p = new Path();
        paint.setColor(-1275068417);
        paint.setAntiAlias(true);
        paint.setStrokeWidth(3.0f);
        Paint.Cap cap = Paint.Cap.ROUND;
        paint.setStrokeCap(cap);
        Paint.Style style = Paint.Style.STROKE;
        paint.setStyle(style);
        paint2.setColor(1711276031);
        paint2.setAntiAlias(true);
        paint2.setStrokeWidth(2.0f);
        paint2.setStrokeCap(cap);
        paint2.setStyle(style);
        paint2.setPathEffect(new DashPathEffect(new float[]{5.0f, 10.0f}, 0.0f));
        a[] aVarArr = {new a(this, -1.0f, -1.0f, 1.0f), new a(this, -1.0f, 1.0f, 1.0f), new a(this, 1.0f, 1.0f, 1.0f), new a(this, 1.0f, -1.0f, 1.0f), new a(this, -1.0f, -1.0f, -1.0f), new a(this, -1.0f, 1.0f, -1.0f), new a(this, 1.0f, 1.0f, -1.0f), new a(this, 1.0f, -1.0f, -1.0f)};
        this.f20749m = aVarArr;
        a aVar = aVarArr[0];
        a aVar2 = aVarArr[1];
        g gVar = new g(i6, aVar, aVar2);
        a aVar3 = aVarArr[2];
        g gVar2 = new g(i6, aVar2, aVar3);
        a aVar4 = aVarArr[3];
        g gVar3 = new g(i6, aVar3, aVar4);
        g gVar4 = new g(i6, aVar4, aVar);
        a aVar5 = aVarArr[4];
        g gVar5 = new g(i6, aVar, aVar5);
        a aVar6 = aVarArr[5];
        g gVar6 = new g(i6, aVar2, aVar6);
        a aVar7 = aVarArr[6];
        g gVar7 = new g(i6, aVar3, aVar7);
        a aVar8 = aVarArr[7];
        this.f20750n = new g[]{gVar, gVar2, gVar3, gVar4, gVar5, gVar6, gVar7, new g(i6, aVar4, aVar8), new g(i6, aVar5, aVar6), new g(i6, aVar6, aVar7), new g(i6, aVar7, aVar8), new g(i6, aVar8, aVar5)};
    }

    private int getMaxSize() {
        return Math.min(getWidth(), getHeight());
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        g[] gVarArr;
        canvas.save();
        canvas.translate(getWidth() / 2, getHeight() / 2);
        int maxSize = getMaxSize();
        a[] aVarArr = this.f20749m;
        int i6 = 0;
        for (int length = aVarArr.length; i6 < length; length = length) {
            a aVar = aVarArr[i6];
            Cube cube = aVar.f20762h;
            double d6 = 0.0f;
            double sin = Math.sin(d6);
            double d7 = aVar.f20759c;
            double cos = Math.cos(d6);
            a[] aVarArr2 = aVarArr;
            double d8 = aVar.f20758b;
            aVar.e = (float) ((cos * d8) + (sin * d7));
            aVar.f20761f = (float) ((Math.cos(d6) * d7) - (Math.sin(d6) * d8));
            double sin2 = Math.sin(d6) * aVar.f20761f;
            double cos2 = Math.cos(d6);
            double d9 = aVar.f20757a;
            aVar.f20760d = (float) ((cos2 * d9) + sin2);
            float cos3 = (float) ((Math.cos(d6) * aVar.f20761f) - (Math.sin(d6) * d9));
            aVar.f20761f = cos3;
            float f6 = maxSize * 3.0f;
            float f7 = cos3 + 10.0f;
            aVar.f20760d = (aVar.f20760d * f6) / f7;
            aVar.e = (f6 * aVar.e) / f7;
            i6++;
            aVarArr = aVarArr2;
        }
        a[] aVarArr3 = aVarArr;
        int i7 = 0;
        while (true) {
            gVarArr = this.f20750n;
            if (i7 >= 4) {
                break;
            }
            a aVar2 = aVarArr3[i7];
            if (aVar2.f20760d >= gVarArr[8].G(aVar2.e) && aVar2.f20760d <= gVarArr[10].G(aVar2.e) && aVar2.e >= gVarArr[11].H(aVar2.f20760d) && aVar2.e <= gVarArr[9].H(aVar2.f20760d)) {
                aVar2.g = true;
            } else {
                aVar2.g = false;
            }
            i7++;
        }
        Path path = this.f20751o;
        path.reset();
        Path path2 = this.f20752p;
        path2.reset();
        for (g gVar : gVarArr) {
            a aVar3 = (a) gVar.f21504l;
            boolean z5 = aVar3.g;
            a aVar4 = (a) gVar.f21505m;
            if (!z5 && !aVar4.g) {
                path.moveTo(aVar3.f20760d, aVar3.e);
                path.lineTo(aVar4.f20760d, aVar4.e);
            } else {
                path2.moveTo(aVar3.f20760d, aVar3.e);
                path2.lineTo(aVar4.f20760d, aVar4.e);
            }
        }
        canvas.drawPath(path2, this.f20748l);
        canvas.drawPath(path, this.f20747k);
        canvas.restore();
    }
}
