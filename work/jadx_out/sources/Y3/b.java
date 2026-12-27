package Y3;

import I4.d;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.view.View;
import com.luutinhit.weather.WeatherActivity;
import java.util.ArrayList;
import java.util.Random;

/* loaded from: classes.dex */
public final class b extends View {

    /* renamed from: k, reason: collision with root package name */
    public final Paint f4114k;

    /* renamed from: l, reason: collision with root package name */
    public final Path f4115l;

    /* renamed from: m, reason: collision with root package name */
    public int f4116m;

    /* renamed from: n, reason: collision with root package name */
    public int f4117n;

    /* renamed from: o, reason: collision with root package name */
    public int f4118o;

    /* renamed from: p, reason: collision with root package name */
    public final Random f4119p;

    /* renamed from: q, reason: collision with root package name */
    public ArrayList f4120q;

    /* renamed from: r, reason: collision with root package name */
    public int f4121r;

    /* renamed from: s, reason: collision with root package name */
    public int f4122s;

    /* renamed from: t, reason: collision with root package name */
    public float f4123t;

    /* renamed from: u, reason: collision with root package name */
    public float f4124u;

    /* renamed from: v, reason: collision with root package name */
    public float f4125v;

    /* renamed from: w, reason: collision with root package name */
    public int f4126w;

    /* renamed from: x, reason: collision with root package name */
    public final boolean f4127x;

    public b(WeatherActivity weatherActivity) {
        super(weatherActivity, null);
        this.f4118o = 60;
        this.f4119p = new Random();
        this.f4120q = new ArrayList();
        this.f4121r = 38;
        this.f4122s = 18;
        this.f4123t = 40.0f;
        this.f4124u = 20.0f;
        this.f4125v = 3.0f;
        this.f4126w = 80;
        this.f4127x = true;
        Paint paint = new Paint(1);
        this.f4114k = paint;
        paint.setColor(-1);
        Paint paint2 = this.f4114k;
        if (paint2 != null) {
            paint2.setStyle(Paint.Style.FILL);
            this.f4115l = new Path();
        } else {
            d.i("mPaint");
            throw null;
        }
    }

    /* JADX WARN: Type inference failed for: r5v0, types: [Y3.a, java.lang.Object] */
    public final void a() {
        this.f4120q = new ArrayList();
        if (this.f4116m > 0 && this.f4117n > 0) {
            int i6 = this.f4121r;
            if (i6 <= 0) {
                i6 = 1;
            }
            int i7 = this.f4118o;
            for (int i8 = 0; i8 < i7; i8++) {
                ArrayList arrayList = this.f4120q;
                Random random = this.f4119p;
                int nextInt = random.nextInt(this.f4116m);
                int nextInt2 = random.nextInt(this.f4117n);
                int nextInt3 = random.nextInt(i6);
                float nextFloat = random.nextFloat();
                ?? obj = new Object();
                obj.f4110a = nextInt;
                obj.f4111b = nextInt2;
                obj.f4112c = nextInt3;
                obj.f4113d = nextFloat;
                if (nextInt3 <= 0) {
                    obj.f4112c = 1;
                }
                if (nextFloat < 0.2f) {
                    obj.f4113d = 0.2f;
                } else if (nextFloat > 1.0f) {
                    obj.f4113d = 1.0f;
                }
                arrayList.add(obj);
            }
        }
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        d.e(canvas, "canvas");
        super.onDraw(canvas);
        if (this.f4116m > 0 && this.f4117n > 0) {
            if (this.f4120q.isEmpty()) {
                a();
            }
            int min = Math.min(this.f4118o, this.f4120q.size());
            int i6 = this.f4121r;
            if (i6 <= 0) {
                i6 = 1;
            }
            int i7 = 0;
            int i8 = 0;
            while (i8 < min) {
                a aVar = (a) this.f4120q.get(i8);
                int i9 = aVar.f4110a;
                int i10 = this.f4116m;
                if (i9 > i10 || aVar.f4111b > this.f4117n) {
                    aVar.f4110a = this.f4119p.nextInt(i10);
                    aVar.f4111b = i7;
                }
                int i11 = aVar.f4111b;
                int i12 = this.f4122s;
                int i13 = aVar.f4112c;
                aVar.f4111b = i12 + i13 + i11;
                Path path = this.f4115l;
                if (path != null) {
                    path.reset();
                    float f6 = (this.f4123t * i13) / i6;
                    float f7 = this.f4125v;
                    float f8 = this.f4124u + f6;
                    float f9 = 0.001f + f7;
                    if (f8 < f9) {
                        f8 = f9;
                    }
                    Path path2 = this.f4115l;
                    if (path2 != null) {
                        path2.addCircle(f7, f8, f7, Path.Direction.CW);
                        Path path3 = this.f4115l;
                        if (path3 != null) {
                            path3.moveTo(f7, 0.0f);
                            double d6 = f7;
                            int i14 = i8;
                            double d7 = f8;
                            double pow = Math.pow(d6, 2.0d) - (Math.pow(d6, 4.0d) / Math.pow(d7, 2.0d));
                            if (pow < 0.0d) {
                                pow = 0.0d;
                            }
                            double sqrt = Math.sqrt(pow) + d6;
                            double pow2 = d7 - (Math.pow(d6, 2.0d) / d7);
                            Path path4 = this.f4115l;
                            if (path4 != null) {
                                float f10 = (float) pow2;
                                path4.lineTo((float) sqrt, f10);
                                Path path5 = this.f4115l;
                                if (path5 != null) {
                                    path5.lineTo((float) ((2 * f7) - sqrt), f10);
                                    Path path6 = this.f4115l;
                                    if (path6 != null) {
                                        path6.close();
                                        Path path7 = this.f4115l;
                                        if (path7 != null) {
                                            path7.offset(aVar.f4110a, aVar.f4111b);
                                            if (this.f4127x) {
                                                Paint paint = this.f4114k;
                                                if (paint != null) {
                                                    paint.setAlpha((int) (aVar.f4113d * this.f4126w));
                                                } else {
                                                    d.i("mPaint");
                                                    throw null;
                                                }
                                            } else {
                                                Paint paint2 = this.f4114k;
                                                if (paint2 != null) {
                                                    paint2.setAlpha(this.f4126w);
                                                } else {
                                                    d.i("mPaint");
                                                    throw null;
                                                }
                                            }
                                            Path path8 = this.f4115l;
                                            if (path8 != null) {
                                                Paint paint3 = this.f4114k;
                                                if (paint3 != null) {
                                                    canvas.drawPath(path8, paint3);
                                                    i8 = i14 + 1;
                                                    i7 = 0;
                                                } else {
                                                    d.i("mPaint");
                                                    throw null;
                                                }
                                            } else {
                                                d.i("mPath");
                                                throw null;
                                            }
                                        } else {
                                            d.i("mPath");
                                            throw null;
                                        }
                                    } else {
                                        d.i("mPath");
                                        throw null;
                                    }
                                } else {
                                    d.i("mPath");
                                    throw null;
                                }
                            } else {
                                d.i("mPath");
                                throw null;
                            }
                        } else {
                            d.i("mPath");
                            throw null;
                        }
                    } else {
                        d.i("mPath");
                        throw null;
                    }
                } else {
                    d.i("mPath");
                    throw null;
                }
            }
            if (isAttachedToWindow() && getVisibility() == 0) {
                postInvalidateOnAnimation();
            }
        }
    }

    @Override // android.view.View
    public final void onLayout(boolean z5, int i6, int i7, int i8, int i9) {
        super.onLayout(z5, i6, i7, i8, i9);
        if (getWidth() > 0 && getHeight() > 0) {
            this.f4116m = getWidth();
            this.f4117n = getHeight();
        }
        a();
    }

    public final void setMaxAlpha(float f6) {
        if (f6 <= 0.0f) {
            f6 = 0.01f;
        } else if (f6 > 1.0f) {
            f6 = 1.0f;
        }
        this.f4126w = (int) (255 * f6);
    }

    public final void setMaxLength(float f6) {
        this.f4123t = f6;
    }

    public final void setMaxSpeed(int i6) {
        this.f4121r = i6;
    }

    public final void setMinLength(float f6) {
        this.f4124u = f6;
    }

    public final void setMinSpeed(int i6) {
        this.f4122s = i6;
    }

    public final void setRainCount(int i6) {
        if (i6 < 1) {
            i6 = 1;
        }
        this.f4118o = i6;
        a();
    }

    public final void setWaterRadius(float f6) {
        this.f4125v = f6;
    }
}
