package O3;

import B3.o;
import B3.t;
import P3.l;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapShader;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Shader;
import android.os.Handler;
import android.os.Looper;
import android.support.v4.media.session.i;
import android.text.TextUtils;
import android.util.LruCache;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.google.android.gms.internal.ads.Up;
import com.google.android.renderscript.R;
import com.luutinhit.launcher6.ioslauncher.j;
import com.luutinhit.launcherios.themestudio.PopularThemesActivity;
import com.luutinhit.launcherios.themestudio.ui.SmoothClipFrameLayout;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.concurrent.ExecutorService;
import m3.w;
import r0.AbstractC2049D;
import r0.e0;
import w3.G;
import w3.P;
import w3.a0;

/* loaded from: classes.dex */
public final class e extends AbstractC2049D {

    /* renamed from: H, reason: collision with root package name */
    public static final Object f2344H = new Object();

    /* renamed from: A, reason: collision with root package name */
    public final int f2345A;

    /* renamed from: B, reason: collision with root package name */
    public final int f2346B;

    /* renamed from: C, reason: collision with root package name */
    public final int f2347C;

    /* renamed from: D, reason: collision with root package name */
    public final int f2348D;

    /* renamed from: E, reason: collision with root package name */
    public final float f2349E;

    /* renamed from: F, reason: collision with root package name */
    public final String f2350F;

    /* renamed from: G, reason: collision with root package name */
    public boolean f2351G;

    /* renamed from: n, reason: collision with root package name */
    public final Context f2352n;

    /* renamed from: o, reason: collision with root package name */
    public final ArrayList f2353o;

    /* renamed from: p, reason: collision with root package name */
    public volatile P3.d f2354p;

    /* renamed from: q, reason: collision with root package name */
    public final ExecutorService f2355q;

    /* renamed from: r, reason: collision with root package name */
    public final Handler f2356r;

    /* renamed from: s, reason: collision with root package name */
    public final o f2357s;

    /* renamed from: t, reason: collision with root package name */
    public final LruCache f2358t;

    /* renamed from: u, reason: collision with root package name */
    public final HashSet f2359u;

    /* renamed from: v, reason: collision with root package name */
    public int f2360v;

    /* renamed from: w, reason: collision with root package name */
    public final float f2361w;

    /* renamed from: x, reason: collision with root package name */
    public final float f2362x;

    /* renamed from: y, reason: collision with root package name */
    public final float f2363y;

    /* renamed from: z, reason: collision with root package name */
    public final int f2364z;

    public e(PopularThemesActivity popularThemesActivity, ArrayList arrayList, String str, ExecutorService executorService, o oVar) {
        ArrayList arrayList2 = new ArrayList(16);
        this.f2353o = arrayList2;
        this.f2356r = new Handler(Looper.getMainLooper());
        this.f2358t = new LruCache(16);
        this.f2359u = new HashSet(8);
        this.f2360v = 0;
        this.f2351G = false;
        this.f2352n = popularThemesActivity.getApplicationContext();
        arrayList2.addAll(arrayList);
        this.f2350F = str;
        this.f2355q = executorService;
        this.f2357s = oVar;
        float f6 = popularThemesActivity.getResources().getDisplayMetrics().density;
        this.f2349E = f6;
        this.f2361w = 18.0f * f6;
        this.f2362x = Math.max(1.0f, 1.1f * f6);
        this.f2363y = Math.max(2.0f, f6 * 1.8f);
        this.f2364z = 1728053247;
        this.f2345A = i.l(popularThemesActivity, R.color.ts_glass_selected_border);
        this.f2346B = i.l(popularThemesActivity, R.color.pt_applied_badge_blue);
        this.f2347C = i.l(popularThemesActivity, R.color.pt_pill_bg_glass);
        this.f2348D = i.l(popularThemesActivity, R.color.pt_pill_border_glass);
        r();
    }

    @Override // r0.AbstractC2049D
    public final int c() {
        return this.f2353o.size();
    }

    @Override // r0.AbstractC2049D
    public final long d(int i6) {
        return ((l) this.f2353o.get(i6)).f2536a.hashCode();
    }

    @Override // r0.AbstractC2049D
    public final void k(e0 e0Var, int i6, List list) {
        d dVar = (d) e0Var;
        if (!list.isEmpty() && list.contains(f2344H)) {
            Bitmap bitmap = (Bitmap) this.f2358t.get(((l) this.f2353o.get(i6)).f2536a);
            if (bitmap != null && !bitmap.isRecycled()) {
                dVar.f2339F.setImageBitmap(bitmap);
                return;
            }
            return;
        }
        j(dVar, i6);
    }

    @Override // r0.AbstractC2049D
    public final e0 l(ViewGroup viewGroup, int i6) {
        return new d(Up.g(viewGroup, R.layout.item_popular_theme_card, viewGroup, false), this.f2361w, this.f2346B, this.f2347C, this.f2348D, this.f2349E);
    }

    @Override // r0.AbstractC2049D
    public final void q(e0 e0Var) {
        d dVar = (d) e0Var;
        dVar.f2343J = null;
        dVar.f2339F.setImageDrawable(null);
    }

    @Override // r0.AbstractC2049D
    /* renamed from: s, reason: merged with bridge method [inline-methods] */
    public final void j(d dVar, int i6) {
        float f6;
        int i7;
        int i8;
        int i9;
        final e eVar;
        final d dVar2;
        final l lVar = (l) this.f2353o.get(i6);
        String str = dVar.f2343J;
        String str2 = lVar.f2536a;
        dVar.f2343J = str2;
        boolean equals = TextUtils.equals(str2, this.f2350F);
        SmoothClipFrameLayout smoothClipFrameLayout = dVar.f2338E;
        if (equals) {
            f6 = this.f2363y;
        } else {
            f6 = this.f2362x;
        }
        if (equals) {
            i7 = this.f2345A;
        } else {
            i7 = this.f2364z;
        }
        smoothClipFrameLayout.b(i7, f6);
        TextView textView = dVar.f2340G;
        Context context = textView.getContext();
        String str3 = lVar.f2538c;
        if (TextUtils.isEmpty(str3)) {
            int i10 = lVar.f2537b;
            if (i10 != 0) {
                str3 = context.getString(i10);
            } else {
                str3 = (String) P3.i.c(lVar.a()).f2524b;
            }
        }
        textView.setText(str3);
        View view = dVar.f2341H;
        if (equals) {
            i8 = 0;
        } else {
            i8 = 8;
        }
        view.setVisibility(i8);
        TextView textView2 = dVar.f2342I;
        if (equals) {
            i9 = R.string.popular_themes_active;
        } else {
            i9 = R.string.popular_themes_free;
        }
        textView2.setText(i9);
        Bitmap bitmap = (Bitmap) this.f2358t.get(lVar.f2536a);
        if (bitmap != null && !bitmap.isRecycled()) {
            dVar.f2339F.setImageBitmap(bitmap);
        } else {
            if (!TextUtils.equals(str, lVar.f2536a)) {
                dVar.f2339F.setImageDrawable(null);
            }
            final String str4 = lVar.f2536a;
            if (!this.f2351G && !this.f2355q.isShutdown() && this.f2359u.add(str4)) {
                final int i11 = this.f2360v;
                final P3.d dVar3 = this.f2354p;
                try {
                    eVar = this;
                    dVar2 = dVar;
                } catch (Throwable unused) {
                    eVar = this;
                    dVar2 = dVar;
                }
                try {
                    this.f2355q.execute(new Runnable() { // from class: O3.c
                        /* JADX WARN: Removed duplicated region for block: B:103:0x03e7  */
                        /* JADX WARN: Removed duplicated region for block: B:104:0x03b8  */
                        /* JADX WARN: Removed duplicated region for block: B:106:0x0333  */
                        /* JADX WARN: Removed duplicated region for block: B:107:0x030f  */
                        /* JADX WARN: Removed duplicated region for block: B:108:0x02fb  */
                        /* JADX WARN: Removed duplicated region for block: B:111:0x0224  */
                        /* JADX WARN: Removed duplicated region for block: B:18:0x0219  */
                        /* JADX WARN: Removed duplicated region for block: B:23:0x0234  */
                        /* JADX WARN: Removed duplicated region for block: B:29:0x0253  */
                        /* JADX WARN: Removed duplicated region for block: B:39:0x02d4 A[EDGE_INSN: B:39:0x02d4->B:40:0x02d4 BREAK  A[LOOP:0: B:27:0x024f->B:37:0x02a1], SYNTHETIC] */
                        /* JADX WARN: Removed duplicated region for block: B:42:0x02f8  */
                        /* JADX WARN: Removed duplicated region for block: B:45:0x0306  */
                        /* JADX WARN: Removed duplicated region for block: B:48:0x030c  */
                        /* JADX WARN: Removed duplicated region for block: B:51:0x031f  */
                        /* JADX WARN: Removed duplicated region for block: B:54:0x0353 A[ADDED_TO_REGION] */
                        /* JADX WARN: Removed duplicated region for block: B:59:0x03b4  */
                        /* JADX WARN: Removed duplicated region for block: B:62:0x03d1  */
                        /* JADX WARN: Removed duplicated region for block: B:65:0x03f8  */
                        /* JADX WARN: Removed duplicated region for block: B:70:0x0446  */
                        /* JADX WARN: Removed duplicated region for block: B:74:0x045b  */
                        /* JADX WARN: Removed duplicated region for block: B:89:0x0538  */
                        /* JADX WARN: Removed duplicated region for block: B:91:0x053d  */
                        /* JADX WARN: Removed duplicated region for block: B:95:0x0548  */
                        @Override // java.lang.Runnable
                        /*
                            Code decompiled incorrectly, please refer to instructions dump.
                        */
                        public final void run() {
                            Bitmap bitmap2;
                            BitmapShader bitmapShader;
                            BitmapShader bitmapShader2;
                            Bitmap bitmap3;
                            float f7;
                            float f8;
                            float f9;
                            float f10;
                            float f11;
                            Path path;
                            Matrix matrix;
                            Rect rect;
                            RectF rectF;
                            Paint paint;
                            int d6;
                            P3.d dVar4;
                            Paint paint2;
                            int i12;
                            int i13;
                            boolean z5;
                            Paint paint3;
                            l lVar2;
                            float f12;
                            float f13;
                            int i14;
                            float f14;
                            boolean z6;
                            float f15;
                            int i15;
                            float f16;
                            float f17;
                            Path path2;
                            float f18;
                            float f19;
                            Handler handler;
                            float f20;
                            BitmapShader bitmapShader3;
                            Matrix matrix2;
                            float f21;
                            float f22;
                            Paint paint4;
                            Paint paint5;
                            int i16;
                            float f23;
                            float f24;
                            Paint paint6;
                            float f25;
                            int i17;
                            float f26;
                            float f27;
                            float f28;
                            int i18;
                            Bitmap bitmap4;
                            Bitmap bitmap5;
                            Bitmap[] bitmapArr;
                            Bitmap bitmap6;
                            Bitmap[] bitmapArr2;
                            e eVar2 = e.this;
                            boolean z7 = eVar2.f2351G;
                            Handler handler2 = eVar2.f2356r;
                            String str5 = str4;
                            if (!z7) {
                                int i19 = eVar2.f2360v;
                                int i20 = i11;
                                if (i20 == i19) {
                                    int max = Math.max(64, 280);
                                    int max2 = Math.max(64, 310);
                                    Bitmap.Config config = Bitmap.Config.RGB_565;
                                    Bitmap createBitmap = Bitmap.createBitmap(max, max2, config);
                                    Canvas canvas = new Canvas(createBitmap);
                                    Paint paint7 = new Paint(7);
                                    Path path3 = new Path();
                                    l lVar3 = lVar;
                                    Context context2 = eVar2.f2352n;
                                    String str6 = lVar3.e;
                                    Bitmap L5 = c2.a.L(context2, str6, max, max2, config);
                                    canvas.drawBitmap(L5, 0.0f, 0.0f, paint7);
                                    float f29 = max2;
                                    float f30 = 0.84f * f29;
                                    float f31 = f30 * 0.475f;
                                    float f32 = (max - f31) * 0.5f;
                                    float f33 = (f29 - f30) * 0.5f;
                                    float f34 = f31 * 0.16f;
                                    float max3 = Math.max(2.0f, f31 * 0.042f);
                                    float f35 = f32 + max3;
                                    float f36 = f33 + max3;
                                    float f37 = max3 * 2.0f;
                                    float f38 = f31 - f37;
                                    float f39 = f30 - f37;
                                    float max4 = Math.max(4.0f, f34 - (0.85f * max3));
                                    Bitmap L6 = c2.a.L(context2, str6, Math.max(48, Math.round(f38)), Math.max(80, Math.round(f39)), config);
                                    try {
                                        Bitmap.Config config2 = Bitmap.Config.ARGB_8888;
                                        Bitmap k5 = c2.a.k(L6, 120, false);
                                        bitmap2 = c2.a.c(k5, 12);
                                        if (k5 != L6 && k5 != bitmap2) {
                                            try {
                                                if (!k5.isRecycled()) {
                                                    k5.recycle();
                                                }
                                            } catch (Throwable unused2) {
                                                bitmapShader = null;
                                                paint7.setShader(null);
                                                paint7.setStyle(Paint.Style.FILL);
                                                paint7.setColor(1509949440);
                                                float f40 = 0.4f * max3;
                                                float f41 = max3 * 1.1f;
                                                float f42 = f32 + f31;
                                                float f43 = f33 + f30;
                                                w.b(path3, f32 + f40, f33 + f41, f42 + f40, f43 + f41, f34, f34);
                                                canvas.drawPath(path3, paint7);
                                                paint7.setColor(-15724266);
                                                w.b(path3, f32, f33, f42, f43, f34, f34);
                                                canvas.drawPath(path3, paint7);
                                                float f44 = f35 + f38;
                                                float f45 = f36 + f39;
                                                w.b(path3, f35, f36, f44, f45, max4, max4);
                                                int save = canvas.save();
                                                canvas.clipPath(path3);
                                                bitmapShader2 = bitmapShader;
                                                bitmap3 = bitmap2;
                                                f7 = f45;
                                                canvas.drawBitmap(L6, new Rect(0, 0, L6.getWidth(), L6.getHeight()), new RectF(f35, f36, f44, f7), paint7);
                                                paint7.setColor(-16119283);
                                                float f46 = 0.28f * f38;
                                                float f47 = 0.025f * f39;
                                                f8 = f36;
                                                float max5 = Math.max(2.5f, f47);
                                                float f48 = f47;
                                                float f49 = (0.032f * f39) + f8;
                                                RectF rectF2 = new RectF(a0.a(f38, f46, 0.5f, f35), f49, ((f46 + f38) * 0.5f) + f35, f49 + max5);
                                                float f50 = max5 * 0.5f;
                                                canvas.drawRoundRect(rectF2, f50, f50, paint7);
                                                float f51 = f38 * 0.085f;
                                                f9 = (f38 - (f51 * 2.0f)) / 4.0f;
                                                f10 = 0.74f * f9;
                                                float f52 = (0.13f * f39) + f8;
                                                float f53 = 0.14f * f39;
                                                float f54 = j.f(lVar3.f2548o);
                                                Path path4 = new Path();
                                                j.a(path4, f10, f10, f54);
                                                f11 = f54;
                                                path = path4;
                                                Paint paint8 = new Paint(1);
                                                paint8.setStyle(Paint.Style.STROKE);
                                                paint8.setStrokeWidth(Math.max(0.75f, 0.009f * f38));
                                                paint8.setColor(-1325400065);
                                                Paint paint9 = new Paint(3);
                                                matrix = new Matrix();
                                                rect = new Rect();
                                                rectF = new RectF();
                                                if (lVar3.f2542i == 0) {
                                                }
                                                d6 = P.d(lVar3.f2550q, lVar3.f2551r);
                                                dVar4 = dVar3;
                                                if (dVar4 != null) {
                                                }
                                                paint2 = paint9;
                                                i12 = 0;
                                                i13 = 0;
                                                while (true) {
                                                    z5 = lVar3.f2556w;
                                                    if (i13 < i12) {
                                                    }
                                                    c2.a.l(canvas, r8, r9, r15, r16, r17, r18, r19, z5, d6, bitmapShader2, r23, f35, r25, f38, f39, matrix, r29, paint2, paint, rect, rectF);
                                                    path = r17;
                                                    f7 = r57;
                                                    d6 = d6;
                                                    paint7 = r29;
                                                    lVar3 = r19;
                                                    f8 = r25;
                                                    f10 = r15;
                                                    i13 = r56 + 1;
                                                    i12 = r55;
                                                    f9 = r58;
                                                    path3 = r2;
                                                    f11 = r16;
                                                    bitmap3 = r23;
                                                }
                                                float f55 = f7;
                                                paint3 = paint7;
                                                lVar2 = lVar3;
                                                Path path5 = path3;
                                                Bitmap bitmap7 = bitmap3;
                                                f12 = f8;
                                                f13 = f11;
                                                i14 = d6;
                                                f14 = f38;
                                                z6 = z5;
                                                f15 = 0.135f * f39;
                                                i15 = lVar2.f2553t;
                                                if (i15 != 1) {
                                                }
                                                float f56 = f55 - f15;
                                                if (i15 == 1) {
                                                }
                                                float f57 = f56 - f48;
                                                if (i15 != 1) {
                                                }
                                                Path path6 = new Path();
                                                if (f17 <= 0.0f) {
                                                }
                                                int save2 = canvas.save();
                                                canvas.clipPath(path2);
                                                if (bitmapShader2 == null) {
                                                }
                                                f20 = f12;
                                                bitmapShader3 = bitmapShader2;
                                                matrix2 = matrix;
                                                f21 = f15;
                                                f22 = f13;
                                                paint4 = paint3;
                                                paint5 = paint;
                                                if (!z6) {
                                                }
                                                paint4.setColor(i16);
                                                float f58 = f19 + f16;
                                                float f59 = f18 - f16;
                                                float f60 = f57 + f21;
                                                Paint paint10 = paint4;
                                                canvas.drawRect(f58, f57, f59, f60, paint10);
                                                if (i14 == 0) {
                                                }
                                                int i21 = G.f24578a;
                                                i17 = lVar2.f2552s;
                                                int i22 = i14;
                                                if (i17 == 1) {
                                                }
                                                canvas.save();
                                                canvas.translate(f23, f25);
                                                f26 = f19;
                                                f27 = f23;
                                                f28 = f25;
                                                G.f(canvas, null, Math.round(f14 - (f16 * 2.0f)), Math.round(f21), Math.max(0.75f, f14 / 180.0f), lVar2.f2536a.hashCode(), lVar2.f2552s, 0.95f);
                                                canvas.restore();
                                                canvas.restoreToCount(save2);
                                                canvas.drawPath(path2, paint5);
                                                if (dVar4 != null) {
                                                }
                                                i18 = 0;
                                                if (i18 > 0) {
                                                }
                                                bitmap4 = bitmap7;
                                                Paint paint11 = paint6;
                                                canvas.restoreToCount(save);
                                                paint11.setShader(null);
                                                paint11.setStyle(Paint.Style.STROKE);
                                                paint11.setStrokeWidth(Math.max(1.0f, 0.016f * f31));
                                                paint11.setColor(-1495407894);
                                                w.b(path5, f32, f33, f42, f43, f34, f34);
                                                canvas.drawPath(path5, paint11);
                                                canvas.setBitmap(null);
                                                if (!L5.isRecycled()) {
                                                }
                                                if (L6 != L5) {
                                                }
                                                if (bitmap4 != null) {
                                                }
                                                handler.post(new D3.l(eVar2, str5, i20, createBitmap, dVar2, 3));
                                                return;
                                            }
                                        }
                                        Shader.TileMode tileMode = Shader.TileMode.CLAMP;
                                        bitmapShader = new BitmapShader(bitmap2, tileMode, tileMode);
                                    } catch (Throwable unused3) {
                                        bitmap2 = null;
                                    }
                                    paint7.setShader(null);
                                    paint7.setStyle(Paint.Style.FILL);
                                    paint7.setColor(1509949440);
                                    float f402 = 0.4f * max3;
                                    float f412 = max3 * 1.1f;
                                    float f422 = f32 + f31;
                                    float f432 = f33 + f30;
                                    w.b(path3, f32 + f402, f33 + f412, f422 + f402, f432 + f412, f34, f34);
                                    canvas.drawPath(path3, paint7);
                                    paint7.setColor(-15724266);
                                    w.b(path3, f32, f33, f422, f432, f34, f34);
                                    canvas.drawPath(path3, paint7);
                                    float f442 = f35 + f38;
                                    float f452 = f36 + f39;
                                    w.b(path3, f35, f36, f442, f452, max4, max4);
                                    int save3 = canvas.save();
                                    canvas.clipPath(path3);
                                    bitmapShader2 = bitmapShader;
                                    bitmap3 = bitmap2;
                                    f7 = f452;
                                    canvas.drawBitmap(L6, new Rect(0, 0, L6.getWidth(), L6.getHeight()), new RectF(f35, f36, f442, f7), paint7);
                                    paint7.setColor(-16119283);
                                    float f462 = 0.28f * f38;
                                    float f472 = 0.025f * f39;
                                    f8 = f36;
                                    float max52 = Math.max(2.5f, f472);
                                    float f482 = f472;
                                    float f492 = (0.032f * f39) + f8;
                                    RectF rectF22 = new RectF(a0.a(f38, f462, 0.5f, f35), f492, ((f462 + f38) * 0.5f) + f35, f492 + max52);
                                    float f502 = max52 * 0.5f;
                                    canvas.drawRoundRect(rectF22, f502, f502, paint7);
                                    float f512 = f38 * 0.085f;
                                    f9 = (f38 - (f512 * 2.0f)) / 4.0f;
                                    f10 = 0.74f * f9;
                                    float f522 = (0.13f * f39) + f8;
                                    float f532 = 0.14f * f39;
                                    float f542 = j.f(lVar3.f2548o);
                                    Path path42 = new Path();
                                    j.a(path42, f10, f10, f542);
                                    f11 = f542;
                                    path = path42;
                                    Paint paint82 = new Paint(1);
                                    paint82.setStyle(Paint.Style.STROKE);
                                    paint82.setStrokeWidth(Math.max(0.75f, 0.009f * f38));
                                    paint82.setColor(-1325400065);
                                    Paint paint92 = new Paint(3);
                                    matrix = new Matrix();
                                    rect = new Rect();
                                    rectF = new RectF();
                                    if (lVar3.f2542i == 0) {
                                        paint = paint82;
                                        if (lVar3.f2541h != 3) {
                                            d6 = 0;
                                            dVar4 = dVar3;
                                            if (dVar4 != null) {
                                                ArrayList arrayList = dVar4.f2511a;
                                                if (!arrayList.isEmpty()) {
                                                    paint2 = paint92;
                                                    i12 = Math.min(12, arrayList.size());
                                                    i13 = 0;
                                                    while (true) {
                                                        z5 = lVar3.f2556w;
                                                        if (i13 < i12) {
                                                            break;
                                                        }
                                                        int i23 = i12;
                                                        P3.c cVar = (P3.c) dVar4.f2511a.get(i13);
                                                        int i24 = i13;
                                                        float f61 = f7;
                                                        float a6 = a0.a(f9, f10, 0.5f, ((i24 % 4) * f9) + f35 + f512);
                                                        float f62 = ((i24 / 4) * f532) + f522;
                                                        float f63 = f9;
                                                        if (cVar.f2506a == 1 && (bitmapArr2 = cVar.f2510f) != null && bitmapArr2.length > 0) {
                                                            bitmap6 = bitmapArr2[0];
                                                        } else {
                                                            bitmap6 = cVar.e;
                                                        }
                                                        Paint paint12 = paint7;
                                                        Bitmap bitmap8 = bitmap3;
                                                        float f64 = f8;
                                                        float f65 = f11;
                                                        Path path7 = path;
                                                        Bitmap bitmap9 = bitmap6;
                                                        l lVar4 = lVar3;
                                                        Path path8 = path3;
                                                        float f66 = f10;
                                                        c2.a.l(canvas, a6, f62, f66, f65, path7, bitmap9, lVar4, z5, d6, bitmapShader2, bitmap8, f35, f64, f38, f39, matrix, paint12, paint2, paint, rect, rectF);
                                                        path = path7;
                                                        f7 = f61;
                                                        d6 = d6;
                                                        paint7 = paint12;
                                                        lVar3 = lVar4;
                                                        f8 = f64;
                                                        f10 = f66;
                                                        i13 = i24 + 1;
                                                        i12 = i23;
                                                        f9 = f63;
                                                        path3 = path8;
                                                        f11 = f65;
                                                        bitmap3 = bitmap8;
                                                    }
                                                    float f552 = f7;
                                                    paint3 = paint7;
                                                    lVar2 = lVar3;
                                                    Path path52 = path3;
                                                    Bitmap bitmap72 = bitmap3;
                                                    f12 = f8;
                                                    f13 = f11;
                                                    i14 = d6;
                                                    f14 = f38;
                                                    z6 = z5;
                                                    f15 = 0.135f * f39;
                                                    i15 = lVar2.f2553t;
                                                    if (i15 != 1) {
                                                        f16 = 0.0f;
                                                    } else {
                                                        f16 = 0.055f * f14;
                                                    }
                                                    float f562 = f552 - f15;
                                                    if (i15 == 1) {
                                                        f482 = 0.0f;
                                                    }
                                                    float f572 = f562 - f482;
                                                    if (i15 != 1) {
                                                        f17 = 0.0f;
                                                    } else {
                                                        f17 = 0.36f * f15;
                                                    }
                                                    Path path62 = new Path();
                                                    if (f17 <= 0.0f) {
                                                        w.b(path62, f35 + f16, f572, f442 - f16, f572 + f15, f17, f17);
                                                        f18 = f442;
                                                        path2 = path62;
                                                        handler = handler2;
                                                        f19 = f35;
                                                    } else {
                                                        path62.addRect(f35, f572, f442, f572 + f15, Path.Direction.CW);
                                                        path2 = path62;
                                                        f18 = f442;
                                                        f19 = f35;
                                                        handler = handler2;
                                                    }
                                                    int save22 = canvas.save();
                                                    canvas.clipPath(path2);
                                                    if (bitmapShader2 == null && bitmap72 != null && !bitmap72.isRecycled()) {
                                                        matrix.setScale(f14 / Math.max(1.0f, bitmap72.getWidth()), f39 / Math.max(1.0f, bitmap72.getHeight()));
                                                        matrix.postTranslate(f19, f12);
                                                        bitmapShader2.setLocalMatrix(matrix);
                                                        paint3.setShader(bitmapShader2);
                                                        f20 = f12;
                                                        f22 = f13;
                                                        bitmapShader3 = bitmapShader2;
                                                        matrix2 = matrix;
                                                        canvas = canvas;
                                                        f21 = f15;
                                                        paint5 = paint;
                                                        canvas.drawRect(f19 + f16, f572, f18 - f16, f572 + f15, paint3);
                                                        paint4 = paint3;
                                                        paint4.setShader(null);
                                                    } else {
                                                        f20 = f12;
                                                        bitmapShader3 = bitmapShader2;
                                                        matrix2 = matrix;
                                                        f21 = f15;
                                                        f22 = f13;
                                                        paint4 = paint3;
                                                        paint5 = paint;
                                                    }
                                                    if (!z6) {
                                                        i16 = 1477711390;
                                                    } else {
                                                        i16 = 1124073471;
                                                    }
                                                    paint4.setColor(i16);
                                                    float f582 = f19 + f16;
                                                    float f592 = f18 - f16;
                                                    float f602 = f572 + f21;
                                                    Paint paint102 = paint4;
                                                    canvas.drawRect(f582, f572, f592, f602, paint102);
                                                    if (i14 == 0) {
                                                        paint102.setColor(i14);
                                                        canvas.drawRect(f582, f572, f592, f602, paint102);
                                                        f23 = f582;
                                                        f25 = f572;
                                                        f24 = f39;
                                                        paint6 = paint102;
                                                    } else {
                                                        f23 = f582;
                                                        f24 = f39;
                                                        paint6 = paint102;
                                                        f25 = f572;
                                                    }
                                                    int i212 = G.f24578a;
                                                    i17 = lVar2.f2552s;
                                                    int i222 = i14;
                                                    if (i17 == 1 && i17 != 3) {
                                                        f26 = f19;
                                                        f28 = f25;
                                                        f27 = f23;
                                                    } else {
                                                        canvas.save();
                                                        canvas.translate(f23, f25);
                                                        f26 = f19;
                                                        f27 = f23;
                                                        f28 = f25;
                                                        G.f(canvas, null, Math.round(f14 - (f16 * 2.0f)), Math.round(f21), Math.max(0.75f, f14 / 180.0f), lVar2.f2536a.hashCode(), lVar2.f2552s, 0.95f);
                                                        canvas.restore();
                                                    }
                                                    canvas.restoreToCount(save22);
                                                    canvas.drawPath(path2, paint5);
                                                    if (dVar4 != null) {
                                                        ArrayList arrayList2 = dVar4.f2512b;
                                                        if (!arrayList2.isEmpty()) {
                                                            i18 = Math.min(4, arrayList2.size());
                                                            if (i18 > 0) {
                                                                float f67 = f21 * 0.68f;
                                                                Path path9 = new Path();
                                                                j.a(path9, f67, f67, f22);
                                                                float f68 = ((f14 - (f16 * 2.0f)) - (0.2f * f21)) / i18;
                                                                float f69 = f27 + (0.1f * f21);
                                                                int i25 = 0;
                                                                while (i25 < i18) {
                                                                    float f70 = f22;
                                                                    P3.c cVar2 = (P3.c) dVar4.f2512b.get(i25);
                                                                    P3.d dVar5 = dVar4;
                                                                    Paint paint13 = paint5;
                                                                    float a7 = a0.a(f68, f67, 0.5f, (i25 * f68) + f69);
                                                                    int i26 = i25;
                                                                    float a8 = a0.a(f21, f67, 0.5f, f28);
                                                                    float f71 = f28;
                                                                    if (cVar2.f2506a == 1 && (bitmapArr = cVar2.f2510f) != null && bitmapArr.length > 0) {
                                                                        bitmap5 = bitmapArr[0];
                                                                    } else {
                                                                        bitmap5 = cVar2.e;
                                                                    }
                                                                    BitmapShader bitmapShader4 = bitmapShader3;
                                                                    Bitmap bitmap10 = bitmap72;
                                                                    boolean z8 = z6;
                                                                    float f72 = f26;
                                                                    float f73 = f14;
                                                                    int i27 = i222;
                                                                    l lVar5 = lVar2;
                                                                    Path path10 = path9;
                                                                    Bitmap bitmap11 = bitmap5;
                                                                    float f74 = f68;
                                                                    c2.a.l(canvas, a7, a8, f67, f70, path10, bitmap11, lVar5, z8, i27, bitmapShader4, bitmap10, f72, f20, f73, f24, matrix2, paint6, paint2, paint13, rect, rectF);
                                                                    i25 = i26 + 1;
                                                                    z6 = z8;
                                                                    bitmap72 = bitmap10;
                                                                    bitmapShader3 = bitmapShader4;
                                                                    i222 = i27;
                                                                    f14 = f73;
                                                                    f26 = f72;
                                                                    path9 = path10;
                                                                    lVar2 = lVar5;
                                                                    paint5 = paint13;
                                                                    dVar4 = dVar5;
                                                                    f28 = f71;
                                                                    f68 = f74;
                                                                    f22 = f70;
                                                                }
                                                            }
                                                            bitmap4 = bitmap72;
                                                            Paint paint112 = paint6;
                                                            canvas.restoreToCount(save3);
                                                            paint112.setShader(null);
                                                            paint112.setStyle(Paint.Style.STROKE);
                                                            paint112.setStrokeWidth(Math.max(1.0f, 0.016f * f31));
                                                            paint112.setColor(-1495407894);
                                                            w.b(path52, f32, f33, f422, f432, f34, f34);
                                                            canvas.drawPath(path52, paint112);
                                                            canvas.setBitmap(null);
                                                            if (!L5.isRecycled()) {
                                                                L5.recycle();
                                                            }
                                                            if (L6 != L5 && !L6.isRecycled()) {
                                                                L6.recycle();
                                                            }
                                                            if (bitmap4 != null && !bitmap4.isRecycled()) {
                                                                bitmap4.recycle();
                                                            }
                                                            handler.post(new D3.l(eVar2, str5, i20, createBitmap, dVar2, 3));
                                                            return;
                                                        }
                                                    }
                                                    i18 = 0;
                                                    if (i18 > 0) {
                                                    }
                                                    bitmap4 = bitmap72;
                                                    Paint paint1122 = paint6;
                                                    canvas.restoreToCount(save3);
                                                    paint1122.setShader(null);
                                                    paint1122.setStyle(Paint.Style.STROKE);
                                                    paint1122.setStrokeWidth(Math.max(1.0f, 0.016f * f31));
                                                    paint1122.setColor(-1495407894);
                                                    w.b(path52, f32, f33, f422, f432, f34, f34);
                                                    canvas.drawPath(path52, paint1122);
                                                    canvas.setBitmap(null);
                                                    if (!L5.isRecycled()) {
                                                    }
                                                    if (L6 != L5) {
                                                        L6.recycle();
                                                    }
                                                    if (bitmap4 != null) {
                                                        bitmap4.recycle();
                                                    }
                                                    handler.post(new D3.l(eVar2, str5, i20, createBitmap, dVar2, 3));
                                                    return;
                                                }
                                            }
                                            paint2 = paint92;
                                            i12 = 0;
                                            i13 = 0;
                                            while (true) {
                                                z5 = lVar3.f2556w;
                                                if (i13 < i12) {
                                                }
                                                c2.a.l(canvas, a6, f62, f66, f65, path7, bitmap9, lVar4, z5, d6, bitmapShader2, bitmap8, f35, f64, f38, f39, matrix, paint12, paint2, paint, rect, rectF);
                                                path = path7;
                                                f7 = f61;
                                                d6 = d6;
                                                paint7 = paint12;
                                                lVar3 = lVar4;
                                                f8 = f64;
                                                f10 = f66;
                                                i13 = i24 + 1;
                                                i12 = i23;
                                                f9 = f63;
                                                path3 = path8;
                                                f11 = f65;
                                                bitmap3 = bitmap8;
                                            }
                                            float f5522 = f7;
                                            paint3 = paint7;
                                            lVar2 = lVar3;
                                            Path path522 = path3;
                                            Bitmap bitmap722 = bitmap3;
                                            f12 = f8;
                                            f13 = f11;
                                            i14 = d6;
                                            f14 = f38;
                                            z6 = z5;
                                            f15 = 0.135f * f39;
                                            i15 = lVar2.f2553t;
                                            if (i15 != 1) {
                                            }
                                            float f5622 = f5522 - f15;
                                            if (i15 == 1) {
                                            }
                                            float f5722 = f5622 - f482;
                                            if (i15 != 1) {
                                            }
                                            Path path622 = new Path();
                                            if (f17 <= 0.0f) {
                                            }
                                            int save222 = canvas.save();
                                            canvas.clipPath(path2);
                                            if (bitmapShader2 == null) {
                                            }
                                            f20 = f12;
                                            bitmapShader3 = bitmapShader2;
                                            matrix2 = matrix;
                                            f21 = f15;
                                            f22 = f13;
                                            paint4 = paint3;
                                            paint5 = paint;
                                            if (!z6) {
                                            }
                                            paint4.setColor(i16);
                                            float f5822 = f19 + f16;
                                            float f5922 = f18 - f16;
                                            float f6022 = f5722 + f21;
                                            Paint paint1022 = paint4;
                                            canvas.drawRect(f5822, f5722, f5922, f6022, paint1022);
                                            if (i14 == 0) {
                                            }
                                            int i2122 = G.f24578a;
                                            i17 = lVar2.f2552s;
                                            int i2222 = i14;
                                            if (i17 == 1) {
                                            }
                                            canvas.save();
                                            canvas.translate(f23, f25);
                                            f26 = f19;
                                            f27 = f23;
                                            f28 = f25;
                                            G.f(canvas, null, Math.round(f14 - (f16 * 2.0f)), Math.round(f21), Math.max(0.75f, f14 / 180.0f), lVar2.f2536a.hashCode(), lVar2.f2552s, 0.95f);
                                            canvas.restore();
                                            canvas.restoreToCount(save222);
                                            canvas.drawPath(path2, paint5);
                                            if (dVar4 != null) {
                                            }
                                            i18 = 0;
                                            if (i18 > 0) {
                                            }
                                            bitmap4 = bitmap722;
                                            Paint paint11222 = paint6;
                                            canvas.restoreToCount(save3);
                                            paint11222.setShader(null);
                                            paint11222.setStyle(Paint.Style.STROKE);
                                            paint11222.setStrokeWidth(Math.max(1.0f, 0.016f * f31));
                                            paint11222.setColor(-1495407894);
                                            w.b(path522, f32, f33, f422, f432, f34, f34);
                                            canvas.drawPath(path522, paint11222);
                                            canvas.setBitmap(null);
                                            if (!L5.isRecycled()) {
                                            }
                                            if (L6 != L5) {
                                            }
                                            if (bitmap4 != null) {
                                            }
                                            handler.post(new D3.l(eVar2, str5, i20, createBitmap, dVar2, 3));
                                            return;
                                        }
                                    } else {
                                        paint = paint82;
                                    }
                                    d6 = P.d(lVar3.f2550q, lVar3.f2551r);
                                    dVar4 = dVar3;
                                    if (dVar4 != null) {
                                    }
                                    paint2 = paint92;
                                    i12 = 0;
                                    i13 = 0;
                                    while (true) {
                                        z5 = lVar3.f2556w;
                                        if (i13 < i12) {
                                        }
                                        c2.a.l(canvas, a6, f62, f66, f65, path7, bitmap9, lVar4, z5, d6, bitmapShader2, bitmap8, f35, f64, f38, f39, matrix, paint12, paint2, paint, rect, rectF);
                                        path = path7;
                                        f7 = f61;
                                        d6 = d6;
                                        paint7 = paint12;
                                        lVar3 = lVar4;
                                        f8 = f64;
                                        f10 = f66;
                                        i13 = i24 + 1;
                                        i12 = i23;
                                        f9 = f63;
                                        path3 = path8;
                                        f11 = f65;
                                        bitmap3 = bitmap8;
                                    }
                                    float f55222 = f7;
                                    paint3 = paint7;
                                    lVar2 = lVar3;
                                    Path path5222 = path3;
                                    Bitmap bitmap7222 = bitmap3;
                                    f12 = f8;
                                    f13 = f11;
                                    i14 = d6;
                                    f14 = f38;
                                    z6 = z5;
                                    f15 = 0.135f * f39;
                                    i15 = lVar2.f2553t;
                                    if (i15 != 1) {
                                    }
                                    float f56222 = f55222 - f15;
                                    if (i15 == 1) {
                                    }
                                    float f57222 = f56222 - f482;
                                    if (i15 != 1) {
                                    }
                                    Path path6222 = new Path();
                                    if (f17 <= 0.0f) {
                                    }
                                    int save2222 = canvas.save();
                                    canvas.clipPath(path2);
                                    if (bitmapShader2 == null) {
                                    }
                                    f20 = f12;
                                    bitmapShader3 = bitmapShader2;
                                    matrix2 = matrix;
                                    f21 = f15;
                                    f22 = f13;
                                    paint4 = paint3;
                                    paint5 = paint;
                                    if (!z6) {
                                    }
                                    paint4.setColor(i16);
                                    float f58222 = f19 + f16;
                                    float f59222 = f18 - f16;
                                    float f60222 = f57222 + f21;
                                    Paint paint10222 = paint4;
                                    canvas.drawRect(f58222, f57222, f59222, f60222, paint10222);
                                    if (i14 == 0) {
                                    }
                                    int i21222 = G.f24578a;
                                    i17 = lVar2.f2552s;
                                    int i22222 = i14;
                                    if (i17 == 1) {
                                    }
                                    canvas.save();
                                    canvas.translate(f23, f25);
                                    f26 = f19;
                                    f27 = f23;
                                    f28 = f25;
                                    G.f(canvas, null, Math.round(f14 - (f16 * 2.0f)), Math.round(f21), Math.max(0.75f, f14 / 180.0f), lVar2.f2536a.hashCode(), lVar2.f2552s, 0.95f);
                                    canvas.restore();
                                    canvas.restoreToCount(save2222);
                                    canvas.drawPath(path2, paint5);
                                    if (dVar4 != null) {
                                    }
                                    i18 = 0;
                                    if (i18 > 0) {
                                    }
                                    bitmap4 = bitmap7222;
                                    Paint paint112222 = paint6;
                                    canvas.restoreToCount(save3);
                                    paint112222.setShader(null);
                                    paint112222.setStyle(Paint.Style.STROKE);
                                    paint112222.setStrokeWidth(Math.max(1.0f, 0.016f * f31));
                                    paint112222.setColor(-1495407894);
                                    w.b(path5222, f32, f33, f422, f432, f34, f34);
                                    canvas.drawPath(path5222, paint112222);
                                    canvas.setBitmap(null);
                                    if (!L5.isRecycled()) {
                                    }
                                    if (L6 != L5) {
                                    }
                                    if (bitmap4 != null) {
                                    }
                                    handler.post(new D3.l(eVar2, str5, i20, createBitmap, dVar2, 3));
                                    return;
                                }
                            }
                            handler2.post(new t(3, eVar2, str5));
                        }
                    });
                } catch (Throwable unused2) {
                    eVar.f2359u.remove(str4);
                    dVar2.f23681k.setOnClickListener(new B3.w(8, this, lVar));
                }
                dVar2.f23681k.setOnClickListener(new B3.w(8, this, lVar));
            }
        }
        dVar2 = dVar;
        dVar2.f23681k.setOnClickListener(new B3.w(8, this, lVar));
    }
}
