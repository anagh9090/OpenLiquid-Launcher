package com.luutinhit.launcher6.appslibrary;

import android.content.ComponentName;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.util.LruCache;
import com.google.android.gms.internal.ads.Up;
import com.google.android.renderscript.R;
import com.luutinhit.launcher6.BubbleTextView;
import com.luutinhit.launcher6.C1558c;
import com.luutinhit.launcher6.FastBitmapDrawable;
import com.luutinhit.launcher6.Launcher;
import com.luutinhit.launcher6.util.CustomIconView;
import java.util.ArrayList;
import m3.C1957e;
import w3.AbstractC2180b;
import w3.C2179a;
import w3.M;

/* loaded from: classes.dex */
public class AppsLibraryBubbleTextView extends BubbleTextView {

    /* renamed from: M1, reason: collision with root package name */
    public static final LruCache f17610M1 = new LruCache(24);

    /* renamed from: N1, reason: collision with root package name */
    public static final Paint f17611N1 = new Paint(3);
    public static final Rect O1 = new Rect();

    /* renamed from: P1, reason: collision with root package name */
    public static Bitmap f17612P1;

    /* renamed from: Q1, reason: collision with root package name */
    public static Bitmap f17613Q1;
    public static int R1;

    /* renamed from: S1, reason: collision with root package name */
    public static int f17614S1;

    /* renamed from: D1, reason: collision with root package name */
    public final Launcher f17615D1;

    /* renamed from: E1, reason: collision with root package name */
    public h f17616E1;

    /* renamed from: F1, reason: collision with root package name */
    public ArrayList f17617F1;

    /* renamed from: G1, reason: collision with root package name */
    public String f17618G1;

    /* renamed from: H1, reason: collision with root package name */
    public ArrayList f17619H1;

    /* renamed from: I1, reason: collision with root package name */
    public m3.u f17620I1;

    /* renamed from: J1, reason: collision with root package name */
    public int f17621J1;

    /* renamed from: K1, reason: collision with root package name */
    public int f17622K1;
    public final int[] L1;

    public AppsLibraryBubbleTextView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        this.f17621J1 = 0;
        this.f17622K1 = 0;
        this.L1 = new int[2];
        if (context instanceof Launcher) {
            this.f17615D1 = (Launcher) context;
        }
    }

    public static void B0(Bitmap bitmap, Bitmap bitmap2, int i6) {
        if (AbstractC2180b.q() && bitmap != null && !bitmap.isRecycled() && bitmap2 != null && !bitmap2.isRecycled() && AbstractC2180b.l(bitmap) == null) {
            AbstractC2180b.r(bitmap, new C2179a(bitmap2, (i6 & 16777215) | 520093696, false));
        }
    }

    public final void A0() {
        C0();
        setGlassEligibleSurface(false);
        this.f17617F1 = null;
        this.f17618G1 = null;
        this.f17619H1 = null;
        r0(null, getIconSize());
        getIconView().setBackground(null);
    }

    public final void C0() {
        m3.u uVar = this.f17620I1;
        if (uVar != null) {
            uVar.c();
            this.f17620I1 = null;
        }
        this.f17621J1 = 0;
        this.f17622K1 = 0;
    }

    @Override // com.luutinhit.launcher6.BubbleTextView
    public final void k0(C1558c c1558c) {
        C0();
        this.f17619H1 = null;
        setGlassEligibleSurface(true);
        super.k0(c1558c);
    }

    @Override // com.luutinhit.launcher6.BubbleTextView, com.luutinhit.launcher6.core.LiquidGlassView, android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        m3.u uVar = this.f17620I1;
        if (uVar != null) {
            uVar.c();
            this.f17620I1 = null;
        }
        super.onDetachedFromWindow();
    }

    @Override // com.luutinhit.launcher6.core.LiquidGlassView, android.view.View
    public final void onDraw(Canvas canvas) {
        Launcher launcher;
        CustomIconView iconView;
        int width;
        C1957e liquidGlassBackdropManager;
        int i6;
        int i7;
        float f6;
        int i8;
        if (this.f17621J1 != 0 && M.K() && AbstractC2180b.q() && (launcher = this.f17615D1) != null && (iconView = getIconView()) != null && iconView.getVisibility() == 0 && iconView.getAlpha() > 0.01f && (width = iconView.getWidth()) > 0 && this.f17622K1 > 0 && (liquidGlassBackdropManager = launcher.getLiquidGlassBackdropManager()) != null) {
            if (this.f17620I1 == null) {
                this.f17620I1 = new m3.u(getContext(), 4);
            }
            boolean z5 = this.f17904I0;
            int i9 = 1;
            int[] iArr = this.L1;
            int i10 = 0;
            if (z5) {
                iArr[0] = Math.round(this.f17906J0);
                iArr[1] = Math.round(this.f17908K0);
            } else {
                float[] fArr = this.f17917Q;
                P(0.0f, 0.0f, fArr);
                iArr[0] = Math.round(fArr[0]);
                iArr[1] = Math.round(fArr[1]);
            }
            int i11 = iArr[0];
            int i12 = iArr[1];
            float left = iconView.getLeft();
            float top = iconView.getTop();
            int i13 = this.f17622K1;
            float f7 = width / i13;
            double d6 = i13;
            int i14 = (int) (d6 / 2.6d);
            int i15 = (int) ((d6 * 0.6d) / 7.800000000000001d);
            int d7 = Up.d(1, i14, f7);
            while (i10 < 4) {
                if ((this.f17621J1 & (i9 << i10)) == 0) {
                    i8 = i12;
                    f6 = left;
                    i7 = i15;
                    i6 = i14;
                } else {
                    int i16 = i10 % 2;
                    int i17 = i10 / 2;
                    i6 = i14;
                    i7 = i15;
                    f6 = left;
                    i8 = i12;
                    this.f17620I1.a(canvas, i10, ((((i16 + i9) * i15) + (i16 * i14)) * f7) + left, ((((i17 + i9) * i15) + (i17 * i14)) * f7) + top, d7, d7, Math.round(i11 + r12), Math.round(i12 + r13), 1.0f, 0.0f, liquidGlassBackdropManager);
                }
                i10++;
                i12 = i8;
                left = f6;
                i14 = i6;
                i15 = i7;
                i9 = 1;
            }
        }
        super.onDraw(canvas);
    }

    @Override // com.luutinhit.launcher6.BubbleTextView
    public final void q0() {
        ArrayList arrayList = this.f17619H1;
        if (arrayList != null && !arrayList.isEmpty()) {
            y0(this.f17619H1);
        } else {
            t0(true);
        }
        h hVar = this.f17616E1;
        if (hVar != null) {
            hVar.c();
        }
    }

    @Override // com.luutinhit.launcher6.BubbleTextView
    public final void u0() {
        super.u0();
        if (this.f17621J1 != 0 && M.K() && AbstractC2180b.q() && AbstractC2180b.q()) {
            invalidate();
        }
    }

    @Override // com.luutinhit.launcher6.BubbleTextView
    public final void v0() {
        super.v0();
        if (this.f17621J1 != 0 && M.K() && AbstractC2180b.q()) {
            m3.u uVar = this.f17620I1;
            if (uVar != null) {
                uVar.b();
            }
            invalidate();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x0284  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void y0(ArrayList arrayList) {
        Bitmap bitmap;
        boolean z5;
        int i6;
        int i7;
        Bitmap bitmap2;
        int i8;
        boolean z6;
        Bitmap bitmap3;
        Bitmap w5;
        Bitmap e;
        Bitmap bitmap4;
        ArrayList arrayList2 = arrayList;
        setGlassEligibleSurface(false);
        this.f17619H1 = arrayList2;
        if (arrayList2 != null && !arrayList2.isEmpty() && this.f17615D1 != null) {
            if (!arrayList2.isEmpty() && arrayList2.get(0) != null && ((C1558c) arrayList2.get(0)).f17840C != null && !((C1558c) arrayList2.get(0)).f17840C.isRecycled()) {
                int width = ((C1558c) arrayList2.get(0)).f17840C.getWidth();
                if (width <= 0) {
                    this.f17621J1 = 0;
                    this.f17622K1 = 0;
                } else {
                    int min = Math.min(arrayList2.size() - 3, 4);
                    if (min <= 0) {
                        this.f17621J1 = 0;
                        this.f17622K1 = 0;
                    } else {
                        int u4 = M.u();
                        Launcher launcher = this.f17615D1;
                        if (launcher != null && launcher.isDarkMode) {
                            z5 = true;
                        } else {
                            z5 = false;
                        }
                        if (AbstractC2180b.q() && ((u4 == 3 && M.K()) || (u4 == 2 && M.L()))) {
                            i6 = 0;
                            for (int i9 = 0; i9 < min; i9++) {
                                C1558c c1558c = (C1558c) arrayList2.get(i9 + 3);
                                if (c1558c != null) {
                                    bitmap4 = c1558c.f17840C;
                                } else {
                                    bitmap4 = null;
                                }
                                if (bitmap4 != null && !bitmap4.isRecycled() && AbstractC2180b.p(bitmap4)) {
                                    i6 |= 1 << i9;
                                }
                            }
                        } else {
                            i6 = 0;
                        }
                        this.f17621J1 = i6;
                        this.f17622K1 = width;
                        if (u4 == 2) {
                            i7 = M.f24667u;
                        } else if (u4 == 3 && z5) {
                            i7 = 1;
                        } else {
                            i7 = 0;
                        }
                        boolean z7 = Launcher.isUseLiquidGlass;
                        StringBuilder sb = new StringBuilder(128);
                        sb.append(width);
                        sb.append(':');
                        sb.append(u4);
                        sb.append(':');
                        sb.append(i7);
                        sb.append(':');
                        sb.append(i6);
                        sb.append(':');
                        sb.append(z7 ? 1 : 0);
                        for (int i10 = 0; i10 < min; i10++) {
                            C1558c c1558c2 = (C1558c) arrayList2.get(i10 + 3);
                            sb.append('|');
                            if (c1558c2 != null) {
                                ComponentName componentName = c1558c2.f17842E;
                                if (componentName != null) {
                                    sb.append(componentName.flattenToShortString());
                                } else {
                                    CharSequence charSequence = c1558c2.f18371y;
                                    if (charSequence != null) {
                                        sb.append(charSequence);
                                    }
                                }
                                if (c1558c2.f17840C != null) {
                                    sb.append('#');
                                    sb.append(System.identityHashCode(c1558c2.f17840C));
                                }
                            }
                        }
                        String sb2 = sb.toString();
                        bitmap = (Bitmap) f17610M1.get(sb2);
                        if (bitmap == null || bitmap.isRecycled()) {
                            double d6 = width;
                            int i11 = i6;
                            int i12 = (int) (d6 / 2.6d);
                            int i13 = (int) ((d6 * 0.6d) / 7.800000000000001d);
                            Bitmap createBitmap = Bitmap.createBitmap(width, width, Bitmap.Config.ARGB_8888);
                            Canvas canvas = new Canvas(createBitmap);
                            int i14 = 0;
                            while (i14 < min) {
                                C1558c c1558c3 = (C1558c) arrayList2.get(i14 + 3);
                                if (c1558c3 != null) {
                                    bitmap2 = c1558c3.f17840C;
                                } else {
                                    bitmap2 = null;
                                }
                                if (bitmap2 == null || bitmap2.isRecycled()) {
                                    i8 = min;
                                } else {
                                    int i15 = i14 % 2;
                                    int i16 = ((i15 + 1) * i13) + (i15 * i12);
                                    int i17 = i14 / 2;
                                    int i18 = ((i17 + 1) * i13) + (i17 * i12);
                                    Rect rect = O1;
                                    i8 = min;
                                    rect.set(i16, i18, i16 + i12, i18 + i12);
                                    if ((i11 & (1 << i14)) != 0) {
                                        z6 = true;
                                    } else {
                                        z6 = false;
                                    }
                                    if (u4 == 0) {
                                        Bitmap t5 = M.t(bitmap2);
                                        if (z7 && t5 != null && !t5.isRecycled() && (e = FastBitmapDrawable.e(t5)) != null && !e.isRecycled()) {
                                            t5 = e;
                                        }
                                        Paint paint = f17611N1;
                                        paint.setColorFilter(null);
                                        if (t5 != null && !t5.isRecycled()) {
                                            canvas.drawBitmap(t5, (Rect) null, rect, paint);
                                        }
                                    } else if (u4 == 3 && M.K()) {
                                        if (z6) {
                                            w5 = M.v(bitmap2, z5);
                                        } else {
                                            w5 = M.w(bitmap2, z5);
                                        }
                                        Paint paint2 = f17611N1;
                                        paint2.setColorFilter(null);
                                        if (w5 != null && !w5.isRecycled()) {
                                            canvas.drawBitmap(w5, (Rect) null, rect, paint2);
                                        }
                                        i14++;
                                        arrayList2 = arrayList;
                                        min = i8;
                                    } else {
                                        if (u4 == 2 && M.L()) {
                                            if (z6) {
                                                Bitmap A5 = M.A(bitmap2);
                                                if (A5 != null && !A5.isRecycled()) {
                                                    M.k(canvas, rect, M.G(M.f24667u));
                                                    Paint paint3 = f17611N1;
                                                    paint3.setColorFilter(M.D(bitmap2));
                                                    canvas.drawBitmap(A5, (Rect) null, rect, paint3);
                                                }
                                            } else {
                                                Bitmap F4 = M.F(bitmap2, M.f24667u);
                                                Paint paint4 = f17611N1;
                                                paint4.setColorFilter(null);
                                                if (F4 != null && !F4.isRecycled()) {
                                                    canvas.drawBitmap(F4, (Rect) null, rect, paint4);
                                                }
                                            }
                                        } else {
                                            if (u4 != 1 || !z7 || (bitmap3 = FastBitmapDrawable.e(bitmap2)) == null || bitmap3.isRecycled()) {
                                                bitmap3 = bitmap2;
                                            }
                                            Paint paint5 = f17611N1;
                                            paint5.setColorFilter(M.p(bitmap2));
                                            canvas.drawBitmap(bitmap3, (Rect) null, rect, paint5);
                                        }
                                        i14++;
                                        arrayList2 = arrayList;
                                        min = i8;
                                    }
                                }
                                i14++;
                                arrayList2 = arrayList;
                                min = i8;
                            }
                            f17611N1.setColorFilter(null);
                            f17610M1.put(sb2, createBitmap);
                            bitmap = createBitmap;
                        }
                        if (bitmap != null) {
                            FastBitmapDrawable createIconDrawable = this.f17615D1.createIconDrawable(bitmap);
                            if (!createIconDrawable.f16790A) {
                                createIconDrawable.f16790A = true;
                                if (createIconDrawable.f16791B) {
                                    createIconDrawable.f16791B = false;
                                    createIconDrawable.f16792C = false;
                                    createIconDrawable.f16793D = 0;
                                    createIconDrawable.f16795F = null;
                                }
                                createIconDrawable.h();
                            }
                            r0(createIconDrawable, getIconSize());
                        }
                        if (this.f17621J1 == 0 && M.K() && AbstractC2180b.q()) {
                            setWillNotDraw(false);
                            invalidate();
                            return;
                        } else {
                            C0();
                            setWillNotDraw(!B());
                            return;
                        }
                    }
                }
            } else {
                this.f17621J1 = 0;
                this.f17622K1 = 0;
            }
            bitmap = null;
            if (bitmap != null) {
            }
            if (this.f17621J1 == 0) {
            }
            C0();
            setWillNotDraw(!B());
            return;
        }
        C0();
        setWillNotDraw(!B());
    }

    public final void z0() {
        int i6;
        Bitmap bitmap;
        Bitmap bitmap2;
        C0();
        this.f17619H1 = null;
        setGlassEligibleSurface(true);
        Launcher launcher = this.f17615D1;
        if (launcher == null) {
            return;
        }
        if (getIconSize() > 0) {
            i6 = getIconSize();
        } else {
            i6 = launcher.getDeviceProfile().f17776G;
        }
        if (i6 <= 0) {
            i6 = getResources().getDimensionPixelSize(R.dimen.app_icon_size);
        }
        int l2 = android.support.v4.media.session.i.l(getContext(), R.color.hidden_folder_locked_bg);
        Bitmap bitmap3 = f17612P1;
        if (bitmap3 != null && !bitmap3.isRecycled() && R1 == i6 && f17614S1 == l2) {
            B0(f17612P1, f17613Q1, l2);
            bitmap2 = f17612P1;
        } else {
            Bitmap.Config config = Bitmap.Config.ARGB_8888;
            Bitmap createBitmap = Bitmap.createBitmap(i6, i6, config);
            Canvas canvas = new Canvas(createBitmap);
            Paint paint = new Paint(1);
            paint.setColor(l2);
            float f6 = i6;
            float f7 = f6 * 0.22f;
            canvas.drawRoundRect(0.0f, 0.0f, f6, f6, f7, f7, paint);
            Drawable drawable = getContext().getDrawable(R.drawable.ic_lock_path);
            if (drawable != null) {
                int i7 = (int) (f6 * 0.25f);
                int i8 = i6 - i7;
                drawable.setBounds(i7, i7, i8, i8);
                drawable.draw(canvas);
                if (AbstractC2180b.q()) {
                    bitmap = Bitmap.createBitmap(i6, i6, config);
                    Canvas canvas2 = new Canvas(bitmap);
                    drawable.draw(canvas2);
                    canvas2.setBitmap(null);
                    canvas.setBitmap(null);
                    f17612P1 = createBitmap;
                    f17613Q1 = bitmap;
                    R1 = i6;
                    f17614S1 = l2;
                    B0(createBitmap, bitmap, l2);
                    bitmap2 = createBitmap;
                }
            }
            bitmap = null;
            canvas.setBitmap(null);
            f17612P1 = createBitmap;
            f17613Q1 = bitmap;
            R1 = i6;
            f17614S1 = l2;
            B0(createBitmap, bitmap, l2);
            bitmap2 = createBitmap;
        }
        r0(launcher.createIconDrawable(bitmap2), getIconSize());
    }
}
