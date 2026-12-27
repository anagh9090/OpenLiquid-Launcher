package com.luutinhit.launcherios.cropper;

import G3.b;
import G3.d;
import G3.f;
import G3.i;
import G3.j;
import G3.k;
import G3.l;
import G3.m;
import G3.n;
import G3.o;
import G3.p;
import G3.q;
import G3.r;
import G3.u;
import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.content.res.TypedArray;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Matrix;
import android.graphics.Rect;
import android.graphics.RectF;
import android.net.Uri;
import android.os.AsyncTask;
import android.os.Bundle;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.util.Pair;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.ProgressBar;
import com.google.android.renderscript.R;
import com.luutinhit.launcherios.g;
import java.io.File;
import java.io.OutputStream;
import java.lang.ref.WeakReference;
import java.util.UUID;

/* loaded from: classes.dex */
public class CropImageView extends FrameLayout {

    /* renamed from: T, reason: collision with root package name */
    public static final /* synthetic */ int f20103T = 0;

    /* renamed from: A, reason: collision with root package name */
    public r f20104A;

    /* renamed from: B, reason: collision with root package name */
    public boolean f20105B;

    /* renamed from: C, reason: collision with root package name */
    public boolean f20106C;

    /* renamed from: D, reason: collision with root package name */
    public boolean f20107D;

    /* renamed from: E, reason: collision with root package name */
    public boolean f20108E;

    /* renamed from: F, reason: collision with root package name */
    public int f20109F;

    /* renamed from: G, reason: collision with root package name */
    public q f20110G;

    /* renamed from: H, reason: collision with root package name */
    public m f20111H;

    /* renamed from: I, reason: collision with root package name */
    public Uri f20112I;

    /* renamed from: J, reason: collision with root package name */
    public int f20113J;

    /* renamed from: K, reason: collision with root package name */
    public float f20114K;

    /* renamed from: L, reason: collision with root package name */
    public float f20115L;

    /* renamed from: M, reason: collision with root package name */
    public float f20116M;

    /* renamed from: N, reason: collision with root package name */
    public RectF f20117N;

    /* renamed from: O, reason: collision with root package name */
    public int f20118O;

    /* renamed from: P, reason: collision with root package name */
    public boolean f20119P;

    /* renamed from: Q, reason: collision with root package name */
    public Uri f20120Q;

    /* renamed from: R, reason: collision with root package name */
    public WeakReference f20121R;

    /* renamed from: S, reason: collision with root package name */
    public WeakReference f20122S;

    /* renamed from: k, reason: collision with root package name */
    public final ImageView f20123k;

    /* renamed from: l, reason: collision with root package name */
    public final CropOverlayView f20124l;

    /* renamed from: m, reason: collision with root package name */
    public final Matrix f20125m;

    /* renamed from: n, reason: collision with root package name */
    public final Matrix f20126n;

    /* renamed from: o, reason: collision with root package name */
    public final ProgressBar f20127o;

    /* renamed from: p, reason: collision with root package name */
    public final float[] f20128p;

    /* renamed from: q, reason: collision with root package name */
    public final float[] f20129q;

    /* renamed from: r, reason: collision with root package name */
    public i f20130r;

    /* renamed from: s, reason: collision with root package name */
    public Bitmap f20131s;

    /* renamed from: t, reason: collision with root package name */
    public int f20132t;

    /* renamed from: u, reason: collision with root package name */
    public int f20133u;

    /* renamed from: v, reason: collision with root package name */
    public boolean f20134v;

    /* renamed from: w, reason: collision with root package name */
    public boolean f20135w;

    /* renamed from: x, reason: collision with root package name */
    public int f20136x;

    /* renamed from: y, reason: collision with root package name */
    public int f20137y;

    /* renamed from: z, reason: collision with root package name */
    public int f20138z;

    public CropImageView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Intent intent;
        Bundle bundleExtra;
        this.f20125m = new Matrix();
        this.f20126n = new Matrix();
        this.f20128p = new float[8];
        this.f20129q = new float[8];
        this.f20105B = false;
        this.f20106C = true;
        this.f20107D = true;
        this.f20108E = true;
        this.f20113J = 1;
        this.f20114K = 1.0f;
        j jVar = null;
        if (context instanceof Activity) {
            intent = ((Activity) context).getIntent();
        } else {
            intent = null;
        }
        if (intent != null && (bundleExtra = intent.getBundleExtra("CROP_IMAGE_EXTRA_BUNDLE")) != null) {
            jVar = (j) bundleExtra.getParcelable("CROP_IMAGE_EXTRA_OPTIONS");
        }
        if (jVar == null) {
            jVar = new j();
            if (attributeSet != null) {
                TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, g.f20310i, 0, 0);
                try {
                    jVar.f1380w = obtainStyledAttributes.getBoolean(10, jVar.f1380w);
                    jVar.f1381x = obtainStyledAttributes.getInteger(0, jVar.f1381x);
                    jVar.f1382y = obtainStyledAttributes.getInteger(1, jVar.f1382y);
                    jVar.f1373p = r.values()[obtainStyledAttributes.getInt(26, jVar.f1373p.ordinal())];
                    jVar.f1376s = obtainStyledAttributes.getBoolean(2, jVar.f1376s);
                    jVar.f1377t = obtainStyledAttributes.getBoolean(24, jVar.f1377t);
                    jVar.f1378u = obtainStyledAttributes.getInteger(19, jVar.f1378u);
                    jVar.f1368k = k.values()[obtainStyledAttributes.getInt(27, jVar.f1368k.ordinal())];
                    jVar.f1372o = l.values()[obtainStyledAttributes.getInt(13, jVar.f1372o.ordinal())];
                    jVar.f1370m = obtainStyledAttributes.getDimension(30, jVar.f1370m);
                    jVar.f1371n = obtainStyledAttributes.getDimension(31, jVar.f1371n);
                    jVar.f1379v = obtainStyledAttributes.getFloat(16, jVar.f1379v);
                    jVar.f1383z = obtainStyledAttributes.getDimension(9, jVar.f1383z);
                    jVar.f1336A = obtainStyledAttributes.getInteger(8, jVar.f1336A);
                    jVar.f1337B = obtainStyledAttributes.getDimension(7, jVar.f1337B);
                    jVar.f1338C = obtainStyledAttributes.getDimension(6, jVar.f1338C);
                    jVar.f1339D = obtainStyledAttributes.getDimension(5, jVar.f1339D);
                    jVar.f1340E = obtainStyledAttributes.getInteger(4, jVar.f1340E);
                    jVar.f1341F = obtainStyledAttributes.getDimension(15, jVar.f1341F);
                    jVar.f1342G = obtainStyledAttributes.getInteger(14, jVar.f1342G);
                    jVar.f1343H = obtainStyledAttributes.getInteger(3, jVar.f1343H);
                    jVar.f1374q = obtainStyledAttributes.getBoolean(28, this.f20106C);
                    jVar.f1375r = obtainStyledAttributes.getBoolean(29, this.f20107D);
                    jVar.f1337B = obtainStyledAttributes.getDimension(7, jVar.f1337B);
                    jVar.f1344I = (int) obtainStyledAttributes.getDimension(23, jVar.f1344I);
                    jVar.f1345J = (int) obtainStyledAttributes.getDimension(22, jVar.f1345J);
                    jVar.f1346K = (int) obtainStyledAttributes.getFloat(21, jVar.f1346K);
                    jVar.f1347L = (int) obtainStyledAttributes.getFloat(20, jVar.f1347L);
                    jVar.f1348M = (int) obtainStyledAttributes.getFloat(18, jVar.f1348M);
                    jVar.f1349N = (int) obtainStyledAttributes.getFloat(17, jVar.f1349N);
                    jVar.f1364c0 = obtainStyledAttributes.getBoolean(11, jVar.f1364c0);
                    jVar.f1365d0 = obtainStyledAttributes.getBoolean(11, jVar.f1365d0);
                    this.f20105B = obtainStyledAttributes.getBoolean(25, this.f20105B);
                    if (obtainStyledAttributes.hasValue(0) && obtainStyledAttributes.hasValue(0) && !obtainStyledAttributes.hasValue(10)) {
                        jVar.f1380w = true;
                    }
                } finally {
                    obtainStyledAttributes.recycle();
                }
            }
        }
        jVar.b();
        this.f20104A = jVar.f1373p;
        this.f20108E = jVar.f1376s;
        this.f20109F = jVar.f1378u;
        this.f20106C = jVar.f1374q;
        this.f20107D = jVar.f1375r;
        this.f20134v = jVar.f1364c0;
        this.f20135w = jVar.f1365d0;
        View inflate = LayoutInflater.from(context).inflate(R.layout.crop_image_view, (ViewGroup) this, true);
        ImageView imageView = (ImageView) inflate.findViewById(R.id.ImageView_image);
        this.f20123k = imageView;
        imageView.setScaleType(ImageView.ScaleType.MATRIX);
        CropOverlayView cropOverlayView = (CropOverlayView) inflate.findViewById(R.id.CropOverlayView);
        this.f20124l = cropOverlayView;
        cropOverlayView.setCropWindowChangeListener(new I0.j(5, this));
        cropOverlayView.setInitialAttributeValues(jVar);
        this.f20127o = (ProgressBar) inflate.findViewById(R.id.CropProgressBar);
        g();
    }

    public final void a(float f6, float f7, boolean z5, boolean z6) {
        float f8;
        float f9;
        float max;
        if (this.f20131s != null) {
            float f10 = 0.0f;
            if (f6 > 0.0f && f7 > 0.0f) {
                Matrix matrix = this.f20125m;
                Matrix matrix2 = this.f20126n;
                matrix.invert(matrix2);
                CropOverlayView cropOverlayView = this.f20124l;
                RectF cropWindowRect = cropOverlayView.getCropWindowRect();
                matrix2.mapRect(cropWindowRect);
                matrix.reset();
                matrix.postTranslate((f6 - this.f20131s.getWidth()) / 2.0f, (f7 - this.f20131s.getHeight()) / 2.0f);
                d();
                int i6 = this.f20133u;
                float[] fArr = this.f20128p;
                if (i6 > 0) {
                    matrix.postRotate(i6, (f.o(fArr) + f.p(fArr)) / 2.0f, (f.q(fArr) + f.m(fArr)) / 2.0f);
                    d();
                }
                float min = Math.min(f6 / (f.p(fArr) - f.o(fArr)), f7 / (f.m(fArr) - f.q(fArr)));
                r rVar = this.f20104A;
                if (rVar == r.f1390k || ((rVar == r.f1391l && min < 1.0f) || (min > 1.0f && this.f20108E))) {
                    matrix.postScale(min, min, (f.o(fArr) + f.p(fArr)) / 2.0f, (f.q(fArr) + f.m(fArr)) / 2.0f);
                    d();
                }
                if (this.f20134v) {
                    f8 = -this.f20114K;
                } else {
                    f8 = this.f20114K;
                }
                if (this.f20135w) {
                    f9 = -this.f20114K;
                } else {
                    f9 = this.f20114K;
                }
                matrix.postScale(f8, f9, (f.o(fArr) + f.p(fArr)) / 2.0f, (f.q(fArr) + f.m(fArr)) / 2.0f);
                d();
                matrix.mapRect(cropWindowRect);
                if (z5) {
                    if (f6 > f.p(fArr) - f.o(fArr)) {
                        max = 0.0f;
                    } else {
                        max = Math.max(Math.min((f6 / 2.0f) - cropWindowRect.centerX(), -f.o(fArr)), getWidth() - f.p(fArr)) / f8;
                    }
                    this.f20115L = max;
                    if (f7 <= f.m(fArr) - f.q(fArr)) {
                        f10 = Math.max(Math.min((f7 / 2.0f) - cropWindowRect.centerY(), -f.q(fArr)), getHeight() - f.m(fArr)) / f9;
                    }
                    this.f20116M = f10;
                } else {
                    this.f20115L = Math.min(Math.max(this.f20115L * f8, -cropWindowRect.left), (-cropWindowRect.right) + f6) / f8;
                    this.f20116M = Math.min(Math.max(this.f20116M * f9, -cropWindowRect.top), (-cropWindowRect.bottom) + f7) / f9;
                }
                matrix.postTranslate(this.f20115L * f8, this.f20116M * f9);
                cropWindowRect.offset(this.f20115L * f8, this.f20116M * f9);
                cropOverlayView.setCropWindowRect(cropWindowRect);
                d();
                cropOverlayView.invalidate();
                ImageView imageView = this.f20123k;
                if (z6) {
                    i iVar = this.f20130r;
                    System.arraycopy(fArr, 0, iVar.f1328n, 0, 8);
                    iVar.f1330p.set(iVar.f1326l.getCropWindowRect());
                    matrix.getValues(iVar.f1332r);
                    imageView.startAnimation(this.f20130r);
                } else {
                    imageView.setImageMatrix(matrix);
                }
                i(false);
            }
        }
    }

    public final void b() {
        Bitmap bitmap = this.f20131s;
        if (bitmap != null && (this.f20138z > 0 || this.f20112I != null)) {
            bitmap.recycle();
        }
        this.f20131s = null;
        this.f20138z = 0;
        this.f20112I = null;
        this.f20113J = 1;
        this.f20133u = 0;
        this.f20114K = 1.0f;
        this.f20115L = 0.0f;
        this.f20116M = 0.0f;
        this.f20125m.reset();
        this.f20120Q = null;
        this.f20123k.setImageBitmap(null);
        f();
    }

    /* JADX WARN: Removed duplicated region for block: B:33:0x008f  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x00cb  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void c(boolean z5, boolean z6) {
        float f6;
        int width = getWidth();
        int height = getHeight();
        if (this.f20131s != null && width > 0 && height > 0) {
            CropOverlayView cropOverlayView = this.f20124l;
            RectF cropWindowRect = cropOverlayView.getCropWindowRect();
            if (z5) {
                if (cropWindowRect.left < 0.0f || cropWindowRect.top < 0.0f || cropWindowRect.right > width || cropWindowRect.bottom > height) {
                    a(width, height, false, false);
                    return;
                }
                return;
            }
            float f7 = 1.0f;
            if (this.f20108E || this.f20114K > 1.0f) {
                if (this.f20114K < this.f20109F) {
                    float f8 = width;
                    if (cropWindowRect.width() < f8 * 0.5f) {
                        float f9 = height;
                        if (cropWindowRect.height() < 0.5f * f9) {
                            f6 = Math.min(this.f20109F, Math.min(f8 / ((cropWindowRect.width() / this.f20114K) / 0.64f), f9 / ((cropWindowRect.height() / this.f20114K) / 0.64f)));
                            if (this.f20114K > 1.0f) {
                                float f10 = width;
                                if (cropWindowRect.width() > f10 * 0.65f || cropWindowRect.height() > height * 0.65f) {
                                    f6 = Math.max(1.0f, Math.min(f10 / ((cropWindowRect.width() / this.f20114K) / 0.51f), height / ((cropWindowRect.height() / this.f20114K) / 0.51f)));
                                }
                            }
                            if (this.f20108E) {
                                f7 = f6;
                            }
                            if (f7 <= 0.0f && f7 != this.f20114K) {
                                if (z6) {
                                    if (this.f20130r == null) {
                                        this.f20130r = new i(this.f20123k, cropOverlayView);
                                    }
                                    i iVar = this.f20130r;
                                    Matrix matrix = this.f20125m;
                                    iVar.reset();
                                    System.arraycopy(this.f20128p, 0, iVar.f1327m, 0, 8);
                                    iVar.f1329o.set(iVar.f1326l.getCropWindowRect());
                                    matrix.getValues(iVar.f1331q);
                                }
                                this.f20114K = f7;
                                a(width, height, true, z6);
                                return;
                            }
                        }
                    }
                }
                f6 = 0.0f;
                if (this.f20114K > 1.0f) {
                }
                if (this.f20108E) {
                }
                if (f7 <= 0.0f) {
                }
            }
        }
    }

    public final void d() {
        float[] fArr = this.f20128p;
        fArr[0] = 0.0f;
        fArr[1] = 0.0f;
        fArr[2] = this.f20131s.getWidth();
        fArr[3] = 0.0f;
        fArr[4] = this.f20131s.getWidth();
        fArr[5] = this.f20131s.getHeight();
        fArr[6] = 0.0f;
        fArr[7] = this.f20131s.getHeight();
        Matrix matrix = this.f20125m;
        matrix.mapPoints(fArr);
        float[] fArr2 = this.f20129q;
        fArr2[0] = 0.0f;
        fArr2[1] = 0.0f;
        fArr2[2] = 100.0f;
        fArr2[3] = 0.0f;
        fArr2[4] = 100.0f;
        fArr2[5] = 100.0f;
        fArr2[6] = 0.0f;
        fArr2[7] = 100.0f;
        matrix.mapPoints(fArr2);
    }

    public final void e(Bitmap bitmap, int i6, Uri uri, int i7, int i8) {
        Bitmap bitmap2 = this.f20131s;
        if (bitmap2 == null || !bitmap2.equals(bitmap)) {
            ImageView imageView = this.f20123k;
            imageView.clearAnimation();
            b();
            this.f20131s = bitmap;
            imageView.setImageBitmap(bitmap);
            this.f20112I = uri;
            this.f20138z = i6;
            this.f20113J = i7;
            this.f20133u = i8;
            a(getWidth(), getHeight(), true, false);
            CropOverlayView cropOverlayView = this.f20124l;
            if (cropOverlayView != null) {
                cropOverlayView.g();
                f();
            }
        }
    }

    public final void f() {
        int i6;
        CropOverlayView cropOverlayView = this.f20124l;
        if (cropOverlayView != null) {
            if (this.f20106C && this.f20131s != null) {
                i6 = 0;
            } else {
                i6 = 4;
            }
            cropOverlayView.setVisibility(i6);
        }
    }

    public final void g() {
        boolean z5;
        int i6 = 0;
        if (this.f20107D && ((this.f20131s == null && this.f20121R != null) || this.f20122S != null)) {
            z5 = true;
        } else {
            z5 = false;
        }
        if (!z5) {
            i6 = 4;
        }
        this.f20127o.setVisibility(i6);
    }

    public Pair<Integer, Integer> getAspectRatio() {
        CropOverlayView cropOverlayView = this.f20124l;
        return new Pair<>(Integer.valueOf(cropOverlayView.getAspectRatioX()), Integer.valueOf(cropOverlayView.getAspectRatioY()));
    }

    public float[] getCropPoints() {
        RectF cropWindowRect = this.f20124l.getCropWindowRect();
        int dimensionPixelSize = getResources().getDimensionPixelSize(R.dimen.crop_delete_edge);
        float[] fArr = new float[8];
        float f6 = cropWindowRect.left;
        float f7 = dimensionPixelSize;
        fArr[0] = f6 + f7;
        float f8 = cropWindowRect.top;
        fArr[1] = f8 + f7;
        float f9 = cropWindowRect.right;
        fArr[2] = f9 - f7;
        fArr[3] = f8 + f7;
        fArr[4] = f9 - f7;
        float f10 = cropWindowRect.bottom;
        fArr[5] = f10 - f7;
        fArr[6] = f6 + f7;
        fArr[7] = f10 - f7;
        Matrix matrix = this.f20125m;
        Matrix matrix2 = this.f20126n;
        matrix.invert(matrix2);
        matrix2.mapPoints(fArr);
        for (int i6 = 0; i6 < 8; i6++) {
            fArr[i6] = fArr[i6] * this.f20113J;
        }
        return fArr;
    }

    public Rect getCropRect() {
        int i6 = this.f20113J;
        Bitmap bitmap = this.f20131s;
        if (bitmap == null) {
            return null;
        }
        float[] cropPoints = getCropPoints();
        int width = bitmap.getWidth() * i6;
        int height = bitmap.getHeight() * i6;
        CropOverlayView cropOverlayView = this.f20124l;
        return f.n(cropPoints, width, height, cropOverlayView.f20143E, cropOverlayView.getAspectRatioX(), cropOverlayView.getAspectRatioY());
    }

    public k getCropShape() {
        return this.f20124l.getCropShape();
    }

    public RectF getCropWindowRect() {
        CropOverlayView cropOverlayView = this.f20124l;
        if (cropOverlayView == null) {
            return null;
        }
        return cropOverlayView.getCropWindowRect();
    }

    public Bitmap getCroppedImage() {
        Bitmap bitmap;
        if (this.f20131s != null) {
            this.f20123k.clearAnimation();
            Uri uri = this.f20112I;
            CropOverlayView cropOverlayView = this.f20124l;
            if (uri != null && this.f20113J > 1) {
                bitmap = f.d(getContext(), this.f20112I, getCropPoints(), this.f20133u, this.f20131s.getWidth() * this.f20113J, this.f20131s.getHeight() * this.f20113J, cropOverlayView.f20143E, cropOverlayView.getAspectRatioX(), cropOverlayView.getAspectRatioY(), 0, 0, this.f20134v, this.f20135w).f1310a;
            } else {
                bitmap = f.f(this.f20131s, getCropPoints(), this.f20133u, cropOverlayView.f20143E, cropOverlayView.getAspectRatioX(), cropOverlayView.getAspectRatioY(), this.f20134v, this.f20135w).f1310a;
            }
            return f.r(bitmap, 0, 0, 1);
        }
        return null;
    }

    public void getCroppedImageAsync() {
        if (this.f20111H != null) {
            h(0, 0, 1, null, null, 0);
            return;
        }
        throw new IllegalArgumentException("mOnCropImageCompleteListener is not set");
    }

    public l getGuidelines() {
        return this.f20124l.getGuidelines();
    }

    public int getImageResource() {
        return this.f20138z;
    }

    public Uri getImageUri() {
        return this.f20112I;
    }

    public int getMaxZoom() {
        return this.f20109F;
    }

    public int getRotatedDegrees() {
        return this.f20133u;
    }

    public r getScaleType() {
        return this.f20104A;
    }

    public Rect getWholeImageRect() {
        int i6 = this.f20113J;
        Bitmap bitmap = this.f20131s;
        if (bitmap == null) {
            return null;
        }
        return new Rect(0, 0, bitmap.getWidth() * i6, bitmap.getHeight() * i6);
    }

    public final void h(int i6, int i7, int i8, Uri uri, Bitmap.CompressFormat compressFormat, int i9) {
        b bVar;
        int i10;
        int i11;
        Bitmap bitmap = this.f20131s;
        if (bitmap != null) {
            this.f20123k.clearAnimation();
            WeakReference weakReference = this.f20122S;
            if (weakReference != null) {
                bVar = (b) weakReference.get();
            } else {
                bVar = null;
            }
            if (bVar != null) {
                bVar.cancel(true);
            }
            if (i8 != 1) {
                i10 = i6;
            } else {
                i10 = 0;
            }
            if (i8 != 1) {
                i11 = i7;
            } else {
                i11 = 0;
            }
            int width = this.f20113J * bitmap.getWidth();
            int height = bitmap.getHeight();
            int i12 = this.f20113J;
            int i13 = height * i12;
            Uri uri2 = this.f20112I;
            CropOverlayView cropOverlayView = this.f20124l;
            if (uri2 == null || (i12 <= 1 && i8 != 2)) {
                this.f20122S = new WeakReference(new b(this, bitmap, getCropPoints(), this.f20133u, cropOverlayView.f20143E, cropOverlayView.getAspectRatioX(), cropOverlayView.getAspectRatioY(), i10, i11, this.f20134v, this.f20135w, i8, uri, compressFormat, i9));
            } else {
                this.f20122S = new WeakReference(new b(this, this.f20112I, getCropPoints(), this.f20133u, width, i13, cropOverlayView.f20143E, cropOverlayView.getAspectRatioX(), cropOverlayView.getAspectRatioY(), i10, i11, this.f20134v, this.f20135w, i8, uri, compressFormat, i9));
            }
            ((b) this.f20122S.get()).executeOnExecutor(AsyncTask.THREAD_POOL_EXECUTOR, new Void[0]);
            g();
        }
    }

    public final void i(boolean z5) {
        float[] fArr;
        Bitmap bitmap = this.f20131s;
        CropOverlayView cropOverlayView = this.f20124l;
        if (bitmap != null && !z5) {
            float[] fArr2 = this.f20129q;
            float p5 = (this.f20113J * 100.0f) / (f.p(fArr2) - f.o(fArr2));
            float m5 = (this.f20113J * 100.0f) / (f.m(fArr2) - f.q(fArr2));
            float width = getWidth();
            float height = getHeight();
            u uVar = cropOverlayView.f20154m;
            uVar.e = width;
            uVar.f1399f = height;
            uVar.f1403k = p5;
            uVar.f1404l = m5;
        }
        if (z5) {
            fArr = null;
        } else {
            fArr = this.f20128p;
        }
        cropOverlayView.h(fArr, getWidth(), getHeight());
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z5, int i6, int i7, int i8, int i9) {
        super.onLayout(z5, i6, i7, i8, i9);
        if (this.f20136x > 0 && this.f20137y > 0) {
            ViewGroup.LayoutParams layoutParams = getLayoutParams();
            layoutParams.width = this.f20136x;
            layoutParams.height = this.f20137y;
            setLayoutParams(layoutParams);
            if (this.f20131s != null) {
                float f6 = i8 - i6;
                float f7 = i9 - i7;
                a(f6, f7, true, false);
                if (this.f20117N != null) {
                    int i10 = this.f20118O;
                    if (i10 != this.f20132t) {
                        this.f20133u = i10;
                        a(f6, f7, true, false);
                    }
                    this.f20125m.mapRect(this.f20117N);
                    RectF rectF = this.f20117N;
                    CropOverlayView cropOverlayView = this.f20124l;
                    cropOverlayView.setCropWindowRect(rectF);
                    c(false, false);
                    RectF cropWindowRect = cropOverlayView.getCropWindowRect();
                    cropOverlayView.d(cropWindowRect);
                    cropOverlayView.f20154m.f1395a.set(cropWindowRect);
                    this.f20117N = null;
                    return;
                }
                if (this.f20119P) {
                    this.f20119P = false;
                    c(false, false);
                    return;
                }
                return;
            }
            i(true);
            return;
        }
        i(true);
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i6, int i7) {
        double d6;
        double d7;
        int width;
        int i8;
        super.onMeasure(i6, i7);
        int mode = View.MeasureSpec.getMode(i6);
        int size = View.MeasureSpec.getSize(i6);
        int mode2 = View.MeasureSpec.getMode(i7);
        int size2 = View.MeasureSpec.getSize(i7);
        Bitmap bitmap = this.f20131s;
        if (bitmap != null) {
            if (size2 == 0) {
                size2 = bitmap.getHeight();
            }
            if (size < this.f20131s.getWidth()) {
                d6 = size / this.f20131s.getWidth();
            } else {
                d6 = Double.POSITIVE_INFINITY;
            }
            if (size2 < this.f20131s.getHeight()) {
                d7 = size2 / this.f20131s.getHeight();
            } else {
                d7 = Double.POSITIVE_INFINITY;
            }
            if (d6 == Double.POSITIVE_INFINITY && d7 == Double.POSITIVE_INFINITY) {
                width = this.f20131s.getWidth();
                i8 = this.f20131s.getHeight();
            } else if (d6 <= d7) {
                i8 = (int) (this.f20131s.getHeight() * d6);
                width = size;
            } else {
                width = (int) (this.f20131s.getWidth() * d7);
                i8 = size2;
            }
            if (mode != 1073741824) {
                if (mode == Integer.MIN_VALUE) {
                    size = Math.min(width, size);
                } else {
                    size = width;
                }
            }
            if (mode2 != 1073741824) {
                if (mode2 == Integer.MIN_VALUE) {
                    size2 = Math.min(i8, size2);
                } else {
                    size2 = i8;
                }
            }
            this.f20136x = size;
            this.f20137y = size2;
            setMeasuredDimension(size, size2);
            return;
        }
        setMeasuredDimension(size, size2);
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x0063  */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void onRestoreInstanceState(Parcelable parcelable) {
        CropImageView cropImageView;
        Bitmap bitmap;
        if (parcelable instanceof Bundle) {
            Bundle bundle = (Bundle) parcelable;
            if (this.f20121R == null && this.f20112I == null && this.f20131s == null && this.f20138z == 0) {
                Uri uri = (Uri) bundle.getParcelable("LOADED_IMAGE_URI");
                if (uri != null) {
                    String string = bundle.getString("LOADED_IMAGE_STATE_BITMAP_KEY");
                    if (string != null) {
                        Pair pair = f.g;
                        if (pair != null && ((String) pair.first).equals(string)) {
                            bitmap = (Bitmap) ((WeakReference) f.g.second).get();
                        } else {
                            bitmap = null;
                        }
                        f.g = null;
                        if (bitmap != null && !bitmap.isRecycled()) {
                            cropImageView = this;
                            cropImageView.e(bitmap, 0, uri, bundle.getInt("LOADED_SAMPLE_SIZE"), 0);
                            if (cropImageView.f20112I == null) {
                                setImageUriAsync(uri);
                            }
                        }
                    }
                    cropImageView = this;
                    if (cropImageView.f20112I == null) {
                    }
                } else {
                    cropImageView = this;
                    int i6 = bundle.getInt("LOADED_IMAGE_RESOURCE");
                    if (i6 > 0) {
                        setImageResource(i6);
                    } else {
                        Uri uri2 = (Uri) bundle.getParcelable("LOADING_IMAGE_URI");
                        if (uri2 != null) {
                            setImageUriAsync(uri2);
                        }
                    }
                }
                int i7 = bundle.getInt("DEGREES_ROTATED");
                cropImageView.f20118O = i7;
                cropImageView.f20133u = i7;
                Rect rect = (Rect) bundle.getParcelable("INITIAL_CROP_RECT");
                CropOverlayView cropOverlayView = cropImageView.f20124l;
                if (rect != null && (rect.width() > 0 || rect.height() > 0)) {
                    cropOverlayView.setInitialCropWindowRect(rect);
                }
                RectF rectF = (RectF) bundle.getParcelable("CROP_WINDOW_RECT");
                if (rectF != null && (rectF.width() > 0.0f || rectF.height() > 0.0f)) {
                    cropImageView.f20117N = rectF;
                }
                cropOverlayView.setCropShape(k.valueOf(bundle.getString("CROP_SHAPE")));
                cropImageView.f20108E = bundle.getBoolean("CROP_AUTO_ZOOM_ENABLED");
                cropImageView.f20109F = bundle.getInt("CROP_MAX_ZOOM");
                cropImageView.f20134v = bundle.getBoolean("CROP_FLIP_HORIZONTALLY");
                cropImageView.f20135w = bundle.getBoolean("CROP_FLIP_VERTICALLY");
            }
            super.onRestoreInstanceState(bundle.getParcelable("instanceState"));
            return;
        }
        super.onRestoreInstanceState(parcelable);
    }

    @Override // android.view.View
    public final Parcelable onSaveInstanceState() {
        d dVar;
        OutputStream outputStream;
        boolean z5 = true;
        if (this.f20112I == null && this.f20131s == null && this.f20138z < 1) {
            return super.onSaveInstanceState();
        }
        Bundle bundle = new Bundle();
        Uri uri = this.f20112I;
        if (this.f20105B && uri == null && this.f20138z < 1) {
            Context context = getContext();
            Bitmap bitmap = this.f20131s;
            Uri uri2 = this.f20120Q;
            Rect rect = f.f1312a;
            try {
                if (uri2 == null) {
                    uri2 = Uri.fromFile(File.createTempFile("aic_state_store_temp", ".jpg", context.getCacheDir()));
                } else if (new File(uri2.getPath()).exists()) {
                    z5 = false;
                }
                if (z5) {
                    Bitmap.CompressFormat compressFormat = Bitmap.CompressFormat.JPEG;
                    try {
                        outputStream = context.getContentResolver().openOutputStream(uri2);
                        try {
                            bitmap.compress(compressFormat, 95, outputStream);
                            f.c(outputStream);
                        } catch (Throwable th) {
                            th = th;
                            f.c(outputStream);
                            throw th;
                        }
                    } catch (Throwable th2) {
                        th = th2;
                        outputStream = null;
                    }
                }
                uri = uri2;
            } catch (Exception unused) {
                uri = null;
            }
            this.f20120Q = uri;
        }
        if (uri != null && this.f20131s != null) {
            String uuid = UUID.randomUUID().toString();
            f.g = new Pair(uuid, new WeakReference(this.f20131s));
            bundle.putString("LOADED_IMAGE_STATE_BITMAP_KEY", uuid);
        }
        WeakReference weakReference = this.f20121R;
        if (weakReference != null && (dVar = (d) weakReference.get()) != null) {
            bundle.putParcelable("LOADING_IMAGE_URI", dVar.f1307b);
        }
        bundle.putParcelable("instanceState", super.onSaveInstanceState());
        bundle.putParcelable("LOADED_IMAGE_URI", uri);
        bundle.putInt("LOADED_IMAGE_RESOURCE", this.f20138z);
        bundle.putInt("LOADED_SAMPLE_SIZE", this.f20113J);
        bundle.putInt("DEGREES_ROTATED", this.f20133u);
        CropOverlayView cropOverlayView = this.f20124l;
        bundle.putParcelable("INITIAL_CROP_RECT", cropOverlayView.getInitialCropWindowRect());
        RectF rectF = f.f1314c;
        rectF.set(cropOverlayView.getCropWindowRect());
        Matrix matrix = this.f20125m;
        Matrix matrix2 = this.f20126n;
        matrix.invert(matrix2);
        matrix2.mapRect(rectF);
        bundle.putParcelable("CROP_WINDOW_RECT", rectF);
        bundle.putString("CROP_SHAPE", cropOverlayView.getCropShape().name());
        bundle.putBoolean("CROP_AUTO_ZOOM_ENABLED", this.f20108E);
        bundle.putInt("CROP_MAX_ZOOM", this.f20109F);
        bundle.putBoolean("CROP_FLIP_HORIZONTALLY", this.f20134v);
        bundle.putBoolean("CROP_FLIP_VERTICALLY", this.f20135w);
        return bundle;
    }

    @Override // android.view.View
    public final void onSizeChanged(int i6, int i7, int i8, int i9) {
        boolean z5;
        super.onSizeChanged(i6, i7, i8, i9);
        if (i8 > 0 && i9 > 0) {
            z5 = true;
        } else {
            z5 = false;
        }
        this.f20119P = z5;
    }

    public void setAutoZoomEnabled(boolean z5) {
        if (this.f20108E != z5) {
            this.f20108E = z5;
            c(false, false);
            this.f20124l.invalidate();
        }
    }

    public void setCropRect(Rect rect) {
        this.f20124l.setInitialCropWindowRect(rect);
    }

    public void setCropShape(k kVar) {
        this.f20124l.setCropShape(kVar);
    }

    public void setFixedAspectRatio(boolean z5) {
        this.f20124l.setFixedAspectRatio(z5);
    }

    public void setFlippedHorizontally(boolean z5) {
        if (this.f20134v != z5) {
            this.f20134v = z5;
            a(getWidth(), getHeight(), true, false);
        }
    }

    public void setFlippedVertically(boolean z5) {
        if (this.f20135w != z5) {
            this.f20135w = z5;
            a(getWidth(), getHeight(), true, false);
        }
    }

    public void setGuidelines(l lVar) {
        this.f20124l.setGuidelines(lVar);
    }

    public void setImageBitmap(Bitmap bitmap) {
        this.f20124l.setInitialCropWindowRect(null);
        e(bitmap, 0, null, 1, 0);
    }

    public void setImageResource(int i6) {
        if (i6 != 0) {
            this.f20124l.setInitialCropWindowRect(null);
            e(BitmapFactory.decodeResource(getResources(), i6), i6, null, 1, 0);
        }
    }

    public void setImageUriAsync(Uri uri) {
        d dVar;
        if (uri != null) {
            WeakReference weakReference = this.f20121R;
            if (weakReference != null) {
                dVar = (d) weakReference.get();
            } else {
                dVar = null;
            }
            if (dVar != null) {
                dVar.cancel(true);
            }
            b();
            this.f20117N = null;
            this.f20118O = 0;
            this.f20124l.setInitialCropWindowRect(null);
            WeakReference weakReference2 = new WeakReference(new d(this, uri));
            this.f20121R = weakReference2;
            ((d) weakReference2.get()).executeOnExecutor(AsyncTask.THREAD_POOL_EXECUTOR, new Void[0]);
            g();
        }
    }

    public void setMaxZoom(int i6) {
        if (this.f20109F != i6 && i6 > 0) {
            this.f20109F = i6;
            c(false, false);
            this.f20124l.invalidate();
        }
    }

    public void setMultiTouchEnabled(boolean z5) {
        CropOverlayView cropOverlayView = this.f20124l;
        if (cropOverlayView.i(z5)) {
            c(false, false);
            cropOverlayView.invalidate();
        }
    }

    public void setOnCropImageCompleteListener(m mVar) {
        this.f20111H = mVar;
    }

    public void setOnSetImageUriCompleteListener(q qVar) {
        this.f20110G = qVar;
    }

    public void setRotatedDegrees(int i6) {
        int i7;
        boolean z5;
        float width;
        float height;
        int i8 = this.f20133u;
        if (i8 != i6) {
            int i9 = i6 - i8;
            if (this.f20131s != null) {
                if (i9 < 0) {
                    i7 = (i9 % 360) + 360;
                } else {
                    i7 = i9 % 360;
                }
                CropOverlayView cropOverlayView = this.f20124l;
                if (!cropOverlayView.f20143E && ((i7 > 45 && i7 < 135) || (i7 > 215 && i7 < 305))) {
                    z5 = true;
                } else {
                    z5 = false;
                }
                RectF rectF = f.f1314c;
                rectF.set(cropOverlayView.getCropWindowRect());
                if (z5) {
                    width = rectF.height();
                } else {
                    width = rectF.width();
                }
                float f6 = width / 2.0f;
                if (z5) {
                    height = rectF.width();
                } else {
                    height = rectF.height();
                }
                float f7 = height / 2.0f;
                if (z5) {
                    boolean z6 = this.f20134v;
                    this.f20134v = this.f20135w;
                    this.f20135w = z6;
                }
                Matrix matrix = this.f20125m;
                Matrix matrix2 = this.f20126n;
                matrix.invert(matrix2);
                float[] fArr = f.f1315d;
                fArr[0] = rectF.centerX();
                fArr[1] = rectF.centerY();
                fArr[2] = 0.0f;
                fArr[3] = 0.0f;
                fArr[4] = 1.0f;
                fArr[5] = 0.0f;
                matrix2.mapPoints(fArr);
                this.f20133u = (this.f20133u + i7) % 360;
                a(getWidth(), getHeight(), true, false);
                float[] fArr2 = f.e;
                matrix.mapPoints(fArr2, fArr);
                float sqrt = (float) (this.f20114K / Math.sqrt(Math.pow(fArr2[5] - fArr2[3], 2.0d) + Math.pow(fArr2[4] - fArr2[2], 2.0d)));
                this.f20114K = sqrt;
                this.f20114K = Math.max(sqrt, 1.0f);
                a(getWidth(), getHeight(), true, false);
                matrix.mapPoints(fArr2, fArr);
                double sqrt2 = Math.sqrt(Math.pow(fArr2[5] - fArr2[3], 2.0d) + Math.pow(fArr2[4] - fArr2[2], 2.0d));
                float f8 = (float) (f6 * sqrt2);
                float f9 = (float) (f7 * sqrt2);
                float f10 = fArr2[0];
                float f11 = fArr2[1];
                rectF.set(f10 - f8, f11 - f9, f10 + f8, f11 + f9);
                cropOverlayView.g();
                cropOverlayView.setCropWindowRect(rectF);
                a(getWidth(), getHeight(), true, false);
                c(false, false);
                RectF cropWindowRect = cropOverlayView.getCropWindowRect();
                cropOverlayView.d(cropWindowRect);
                cropOverlayView.f20154m.f1395a.set(cropWindowRect);
            }
        }
    }

    public void setSaveBitmapToInstanceState(boolean z5) {
        this.f20105B = z5;
    }

    public void setScaleType(r rVar) {
        if (rVar != this.f20104A) {
            this.f20104A = rVar;
            this.f20114K = 1.0f;
            this.f20116M = 0.0f;
            this.f20115L = 0.0f;
            this.f20124l.g();
            requestLayout();
        }
    }

    public void setShowCropOverlay(boolean z5) {
        if (this.f20106C != z5) {
            this.f20106C = z5;
            f();
        }
    }

    public void setShowProgressBar(boolean z5) {
        if (this.f20107D != z5) {
            this.f20107D = z5;
            g();
        }
    }

    public void setSnapRadius(float f6) {
        if (f6 >= 0.0f) {
            this.f20124l.setSnapRadius(f6);
        }
    }

    public void setOnCropWindowChangedListener(p pVar) {
    }

    public void setOnSetCropOverlayMovedListener(n nVar) {
    }

    public void setOnSetCropOverlayReleasedListener(o oVar) {
    }
}
