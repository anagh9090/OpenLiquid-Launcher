package com.luutinhit.wallpaper.livewallpaper;

import android.graphics.Bitmap;
import android.graphics.Rect;
import android.opengl.GLES20;
import java.nio.Buffer;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.FloatBuffer;

/* loaded from: classes.dex */
public final class e {

    /* renamed from: l, reason: collision with root package name */
    public static final float[] f20770l = {0.0f, 0.0f, 0.0f, 1.0f, 1.0f, 1.0f, 0.0f, 0.0f, 1.0f, 1.0f, 1.0f, 0.0f};

    /* renamed from: m, reason: collision with root package name */
    public static int f20771m;

    /* renamed from: n, reason: collision with root package name */
    public static int f20772n;

    /* renamed from: o, reason: collision with root package name */
    public static int f20773o;

    /* renamed from: p, reason: collision with root package name */
    public static int f20774p;

    /* renamed from: q, reason: collision with root package name */
    public static int f20775q;

    /* renamed from: r, reason: collision with root package name */
    public static int f20776r;

    /* renamed from: a, reason: collision with root package name */
    public final float[] f20777a = new float[18];

    /* renamed from: b, reason: collision with root package name */
    public final boolean f20778b;

    /* renamed from: c, reason: collision with root package name */
    public final FloatBuffer f20779c;

    /* renamed from: d, reason: collision with root package name */
    public final FloatBuffer f20780d;
    public final int e;

    /* renamed from: f, reason: collision with root package name */
    public final int f20781f;
    public final int g;

    /* renamed from: h, reason: collision with root package name */
    public final int f20782h;

    /* renamed from: i, reason: collision with root package name */
    public final float f20783i;

    /* renamed from: j, reason: collision with root package name */
    public final int f20784j;

    /* renamed from: k, reason: collision with root package name */
    public final int[] f20785k;

    public e(Bitmap bitmap) {
        this.e = 1;
        this.f20781f = 1;
        this.g = 0;
        this.f20782h = 0;
        int i6 = f20771m;
        this.f20784j = i6;
        this.f20778b = true;
        FloatBuffer asFloatBuffer = ByteBuffer.allocateDirect(72).order(ByteOrder.nativeOrder()).asFloatBuffer();
        asFloatBuffer.position(0);
        this.f20779c = asFloatBuffer;
        float[] fArr = f20770l;
        FloatBuffer asFloatBuffer2 = ByteBuffer.allocateDirect(48).order(ByteOrder.nativeOrder()).asFloatBuffer();
        asFloatBuffer2.position(0);
        asFloatBuffer2.put(fArr);
        asFloatBuffer2.position(0);
        this.f20780d = asFloatBuffer2;
        int width = bitmap.getWidth();
        this.g = width;
        int height = bitmap.getHeight();
        this.f20782h = height;
        this.f20783i = width / height;
        int i7 = height % i6;
        int i8 = i6 + 1;
        int i9 = (width / i8) + 1;
        this.e = i9;
        int i10 = (height / i8) + 1;
        this.f20781f = i10;
        int[] iArr = new int[i9 * i10];
        this.f20785k = iArr;
        if (i9 == 1 && i10 == 1) {
            iArr[0] = com.bumptech.glide.d.I(bitmap);
        } else {
            Rect rect = new Rect();
            for (int i11 = 0; i11 < this.f20781f; i11++) {
                int i12 = 0;
                while (i12 < this.e) {
                    int i13 = this.f20784j;
                    int i14 = this.f20781f - i11;
                    int i15 = i12 + 1;
                    rect.set(i12 * i13, (i14 - 1) * i13, i15 * i13, i14 * i13);
                    if (i7 > 0) {
                        rect.offset(0, (-this.f20784j) + i7);
                    }
                    Bitmap createBitmap = Bitmap.createBitmap(bitmap, rect.left, rect.top, rect.width(), rect.height());
                    this.f20785k[(this.e * i11) + i12] = com.bumptech.glide.d.I(createBitmap);
                    createBitmap.recycle();
                    i12 = i15;
                }
            }
        }
        bitmap.recycle();
    }

    public final void a(float[] fArr) {
        FloatBuffer floatBuffer = this.f20779c;
        int i6 = this.f20782h;
        int i7 = this.g;
        float f6 = this.f20783i;
        int i8 = this.f20784j;
        float[] fArr2 = this.f20777a;
        try {
            if (this.f20778b) {
                GLES20.glUseProgram(f20772n);
                char c6 = 0;
                GLES20.glUniformMatrix4fv(f20776r, 1, false, fArr, 0);
                com.bumptech.glide.d.i("glUniformMatrix4fv");
                GLES20.glEnableVertexAttribArray(f20773o);
                GLES20.glVertexAttribPointer(f20773o, 3, 5126, false, 12, (Buffer) this.f20779c);
                GLES20.glActiveTexture(33984);
                GLES20.glUniform1i(f20775q, 0);
                GLES20.glVertexAttribPointer(f20774p, 2, 5126, false, 8, (Buffer) this.f20780d);
                GLES20.glEnableVertexAttribArray(f20774p);
                int i9 = 0;
                while (i9 < this.f20781f) {
                    int i10 = 0;
                    while (true) {
                        int i11 = this.e;
                        if (i10 < i11) {
                            float f7 = -f6;
                            float f8 = i8;
                            float f9 = i7;
                            float min = Math.min((((i10 * 2.0f) * f8) / f9) - 1.0f, 1.0f) * f7;
                            fArr2[9] = min;
                            fArr2[3] = min;
                            fArr2[c6] = min;
                            float f10 = i6;
                            float min2 = Math.min(((((i9 + 1) * 2.0f) * f8) / f10) - 1.0f, 1.0f);
                            fArr2[16] = min2;
                            fArr2[10] = min2;
                            fArr2[1] = min2;
                            float min3 = f7 * Math.min((((r13 * 2.0f) * f8) / f9) - 1.0f, 1.0f);
                            fArr2[15] = min3;
                            fArr2[12] = min3;
                            fArr2[6] = min3;
                            float min4 = Math.min((((i9 * 2.0f) * f8) / f10) - 1.0f, 1.0f);
                            fArr2[13] = min4;
                            fArr2[7] = min4;
                            fArr2[4] = min4;
                            floatBuffer.put(fArr2);
                            floatBuffer.position(0);
                            GLES20.glBindTexture(3553, this.f20785k[(i11 * i9) + i10]);
                            com.bumptech.glide.d.i("glBindTexture");
                            GLES20.glDrawArrays(4, 0, fArr2.length / 3);
                            i10++;
                            c6 = 0;
                        }
                    }
                    i9++;
                    c6 = 0;
                }
                GLES20.glDisableVertexAttribArray(f20773o);
                GLES20.glDisableVertexAttribArray(f20774p);
            }
        } catch (Throwable unused) {
        }
    }
}
