package com.luutinhit.launcher6;

import android.animation.ValueAnimator;
import android.content.Context;
import android.content.SharedPreferences;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.util.SparseArray;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.animation.AccelerateInterpolator;
import android.view.animation.DecelerateInterpolator;
import com.google.android.gms.internal.ads.Up;
import com.google.android.renderscript.R;
import com.luutinhit.launcher6.DragLayer;
import com.luutinhit.launcher6.core.LiquidGlassView;
import com.luutinhit.launcher6.util.CustomIconView;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Objects;
import l3.SharedPreferencesOnSharedPreferenceChangeListenerC1888a;
import m3.C1957e;
import m3.InterfaceC1961i;
import w3.AbstractC2180b;
import w3.C2192n;
import w3.C2194p;

/* loaded from: classes.dex */
public class FolderIcon extends LiquidGlassView implements O0, SharedPreferences.OnSharedPreferenceChangeListener, InterfaceC1961i {

    /* renamed from: n1, reason: collision with root package name */
    public static boolean f16881n1 = true;

    /* renamed from: o1, reason: collision with root package name */
    public static int f16882o1;

    /* renamed from: p1, reason: collision with root package name */
    public static int f16883p1;

    /* renamed from: q1, reason: collision with root package name */
    public static int f16884q1;

    /* renamed from: r1, reason: collision with root package name */
    public static int f16885r1;

    /* renamed from: P0, reason: collision with root package name */
    public boolean f16886P0;

    /* renamed from: Q0, reason: collision with root package name */
    public Launcher f16887Q0;

    /* renamed from: R0, reason: collision with root package name */
    public Folder f16888R0;

    /* renamed from: S0, reason: collision with root package name */
    public P0 f16889S0;

    /* renamed from: T0, reason: collision with root package name */
    public final V1.l f16890T0;
    public final Z2 U0;

    /* renamed from: V0, reason: collision with root package name */
    public final RectF f16891V0;

    /* renamed from: W0, reason: collision with root package name */
    public BubbleTextView f16892W0;

    /* renamed from: X0, reason: collision with root package name */
    public M0 f16893X0;

    /* renamed from: Y0, reason: collision with root package name */
    public int f16894Y0;

    /* renamed from: Z0, reason: collision with root package name */
    public int f16895Z0;

    /* renamed from: a1, reason: collision with root package name */
    public int f16896a1;

    /* renamed from: b1, reason: collision with root package name */
    public boolean f16897b1;

    /* renamed from: c1, reason: collision with root package name */
    public final Rect f16898c1;

    /* renamed from: d1, reason: collision with root package name */
    public float f16899d1;

    /* renamed from: e1, reason: collision with root package name */
    public boolean f16900e1;

    /* renamed from: f1, reason: collision with root package name */
    public N0 f16901f1;

    /* renamed from: g1, reason: collision with root package name */
    public final N0 f16902g1;
    public final ArrayList h1;

    /* renamed from: i1, reason: collision with root package name */
    public final RunnableC1550a f16903i1;
    public AbstractC1584i1 j1;

    /* renamed from: k1, reason: collision with root package name */
    public m3.u f16904k1;

    /* renamed from: l1, reason: collision with root package name */
    public final float[] f16905l1;
    public final J0 m1;

    public FolderIcon(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f16886P0 = false;
        this.f16891V0 = new RectF();
        this.f16893X0 = null;
        this.f16897b1 = false;
        this.f16898c1 = new Rect();
        this.f16900e1 = true;
        this.f16901f1 = new N0(0.0f, 0.0f, 0.0f);
        this.f16902g1 = new N0(0.0f, 0.0f, 0.0f);
        this.h1 = new ArrayList();
        this.f16903i1 = new RunnableC1550a();
        this.f16905l1 = new float[]{0.0f, 0.0f, 1.0f, 0.0f};
        this.m1 = new J0(0, this);
        this.f16890T0 = new V1.l(this);
        this.U0 = new Z2(this);
        setAccessibilityDelegate(T1.b().f17369f);
        if (context instanceof Launcher) {
            Launcher launcher = (Launcher) context;
            if (Launcher.isUseLiquidGlass && launcher.getLiquidGlassBackdropManager() != null) {
                setBackdropManager(launcher.getLiquidGlassBackdropManager());
            }
        }
    }

    public static N0 k0(int i6, N0 n02) {
        float f6 = M0.f17172m / 3.0f;
        float f7 = f6 / M0.f17170k;
        float f8 = f16882o1;
        float f9 = i6 % 3;
        float f10 = (f9 * f8) + (f6 * f9) + f8;
        float f11 = i6 / 3;
        float f12 = (f8 * f11) + (f6 * f11) + f8;
        if (n02 == null) {
            return new N0(f10, f12, f7);
        }
        n02.f17186a = f10;
        n02.f17187b = f12;
        n02.f17188c = f7;
        return n02;
    }

    public static FolderIcon m0(Launcher launcher, CellLayout cellLayout, P0 p02, X0 x02) {
        int i6;
        int i7 = 1;
        Objects.toString(launcher);
        Objects.toString(cellLayout);
        Objects.toString(p02);
        Objects.toString(x02);
        f16884q1 = cellLayout.getCellWidth();
        f16885r1 = cellLayout.getCellHeight();
        int i8 = launcher.getDeviceProfile().f17776G;
        f16883p1 = i8;
        f16882o1 = i8 / 15;
        FolderIcon folderIcon = (FolderIcon) LayoutInflater.from(launcher).inflate(R.layout.folder_icon, (ViewGroup) cellLayout, false);
        folderIcon.f16887Q0 = launcher;
        BubbleTextView bubbleTextView = (BubbleTextView) folderIcon.findViewById(R.id.folder_icon_name);
        folderIcon.f16892W0 = bubbleTextView;
        bubbleTextView.setGlassEligibleSurface(false);
        folderIcon.f16892W0.setText(p02.f18371y);
        folderIcon.f16892W0.setTextColor(launcher.mIconTextColor);
        folderIcon.f16892W0.getName().measure(0, 0);
        if (Launcher.isUseLiquidGlass) {
            folderIcon.setCornerRadiusFraction(com.luutinhit.launcher6.ioslauncher.j.f18400c);
            folderIcon.setRefractionHeightFraction(0.45f);
            folderIcon.setRefractionAmountFraction(0.45f);
            if (launcher.getLiquidGlassBackdropManager() != null) {
                folderIcon.setBackdropManager(launcher.getLiquidGlassBackdropManager());
            }
        } else {
            folderIcon.f16892W0.getIconView().g();
        }
        folderIcon.setTag(p02);
        folderIcon.setOnClickListener(launcher);
        folderIcon.f16889S0 = p02;
        folderIcon.setContentDescription(String.format(launcher.getString(R.string.folder_name_format), p02.f18371y));
        String str = Folder.f16829l0;
        Folder folder = (Folder) launcher.getLayoutInflater().inflate(R.layout.user_folder, (ViewGroup) null);
        folder.setDragController(launcher.getDragController());
        folder.setFolderIcon(folderIcon);
        folder.f16873s = p02;
        ArrayList arrayList = p02.f17265B;
        Collections.sort(arrayList, Folder.f16831n0);
        FolderPagedView folderPagedView = folder.f16875u;
        folderPagedView.getClass();
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = new ArrayList();
        int size = arrayList.size();
        int i9 = 0;
        while (i9 < size) {
            Object obj = arrayList.get(i9);
            i9++;
            arrayList2.add(folderPagedView.A0((W2) obj));
        }
        folderPagedView.y0(arrayList2.size(), arrayList2, false);
        int size2 = arrayList3.size();
        int i10 = 0;
        while (i10 < size2) {
            Object obj2 = arrayList3.get(i10);
            i10++;
            W2 w22 = (W2) obj2;
            folder.f16873s.g(w22);
            LauncherModel.f(folder.f16871q, w22);
        }
        folder.f16846O = true;
        folder.f0();
        folder.f16873s.f17267D.add(folder);
        if (!Folder.f16829l0.contentEquals(folder.f16873s.f18371y)) {
            folder.f16840I.setText(folder.f16873s.f18371y);
        } else {
            folder.f16840I.setText("");
        }
        folder.f16840I.measure(0, 0);
        if (((DragLayer.LayoutParams) folder.getLayoutParams()) == null) {
            DragLayer.LayoutParams layoutParams = new DragLayer.LayoutParams(0, 0);
            layoutParams.f16730d = true;
            folder.setLayoutParams(layoutParams);
        }
        folder.I();
        folder.f16874t.post(new B0(folder, i7));
        if (Launcher.isUseLiquidGlass) {
            folder.setFolderBackgroundBitmap(folderIcon.getBlurGlassWallpaper());
        } else {
            if (launcher.isDarkMode) {
                i6 = R.drawable.folder_background_dark;
            } else {
                i6 = R.drawable.folder_background;
            }
            folder.setFolderBackgroundResource(i6);
        }
        folderIcon.f16888R0 = folder;
        folderIcon.f16893X0 = new M0(launcher, folderIcon);
        p02.f17267D.add(folderIcon);
        folderIcon.setOnFocusChangeListener(launcher.mFocusHandler);
        return folderIcon;
    }

    public static Drawable n0(BubbleTextView bubbleTextView) {
        Drawable icon = bubbleTextView.getIcon();
        if (icon instanceof PreloadIconDrawable) {
            return ((PreloadIconDrawable) icon).f17297d;
        }
        return icon;
    }

    @Override // com.luutinhit.launcher6.O0
    public final void A(W2 w22) {
        Objects.toString(w22);
        invalidate();
        requestLayout();
    }

    @Override // com.luutinhit.launcher6.core.LiquidGlassView
    public final void H() {
        super.H();
        m3.u uVar = this.f16904k1;
        if (uVar != null) {
            uVar.b();
            invalidate();
        }
    }

    @Override // com.luutinhit.launcher6.O0
    public final void a(String str) {
        this.f16892W0.setText(str);
        setContentDescription(String.format(getContext().getString(R.string.folder_name_format), str));
    }

    @Override // android.view.View
    public final void cancelLongPress() {
        super.cancelLongPress();
        this.f16890T0.c();
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x008c  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x00c8 A[Catch: all -> 0x0015, TRY_LEAVE, TryCatch #0 {all -> 0x0015, blocks: (B:2:0x0000, B:7:0x0009, B:9:0x000f, B:13:0x0019, B:15:0x0024, B:16:0x0045, B:18:0x0059, B:20:0x0061, B:23:0x0069, B:24:0x0079, B:25:0x0088, B:34:0x00b4, B:36:0x00c0, B:48:0x00c8, B:50:0x0076, B:52:0x0032), top: B:1:0x0000 }] */
    @Override // com.luutinhit.launcher6.core.LiquidGlassView, android.view.ViewGroup, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void dispatchDraw(Canvas canvas) {
        float f6;
        float f7;
        float f8;
        float f9;
        float f10;
        Canvas canvas2;
        try {
            super.dispatchDraw(canvas);
            Folder folder = this.f16888R0;
            if (folder != null) {
                if (folder.getItemCount() != 0 || this.f16897b1) {
                    ArrayList<View> itemsInReadingOrder = this.f16888R0.getItemsInReadingOrder();
                    if (this.f16897b1) {
                        this.f16902g1.f17189d.getIntrinsicWidth();
                        getMeasuredWidth();
                        j0();
                    } else {
                        n0((BubbleTextView) itemsInReadingOrder.get(0)).getIntrinsicWidth();
                        getMeasuredWidth();
                        j0();
                    }
                    int min = Math.min(itemsInReadingOrder.size(), 9);
                    float f11 = 0.0f;
                    if (w3.M.K()) {
                        SparseArray sparseArray = BubbleTextView.f16569x1;
                        if (AbstractC2180b.q()) {
                            boolean z5 = this.f17904I0;
                            float[] fArr = this.f16905l1;
                            if (z5) {
                                fArr[0] = this.f17906J0;
                                fArr[1] = this.f17908K0;
                                fArr[2] = 1.0f;
                                fArr[3] = 0.0f;
                            } else {
                                P(0.0f, 0.0f, fArr);
                            }
                            f11 = fArr[0];
                            f6 = fArr[1];
                            float f12 = fArr[2];
                            f8 = fArr[3];
                            f7 = f12;
                            if (this.f16897b1) {
                                int i6 = min - 1;
                                while (i6 >= 0) {
                                    try {
                                        BubbleTextView bubbleTextView = (BubbleTextView) itemsInReadingOrder.get(i6);
                                        if (!this.h1.contains(bubbleTextView.getTag())) {
                                            Drawable n02 = n0(bubbleTextView);
                                            N0 k02 = k0(i6, this.f16901f1);
                                            this.f16901f1 = k02;
                                            k02.f17189d = n02;
                                            f9 = f11;
                                            f10 = f6;
                                            canvas2 = canvas;
                                            l0(canvas2, k02, i6, f9, f10, f7, f8);
                                        } else {
                                            f9 = f11;
                                            f10 = f6;
                                            canvas2 = canvas;
                                        }
                                        i6--;
                                        canvas = canvas2;
                                        f6 = f10;
                                        f11 = f9;
                                    } catch (Throwable th) {
                                        th = th;
                                        th.getMessage();
                                        return;
                                    }
                                }
                                return;
                            }
                            l0(canvas, this.f16902g1, 0, f11, f6, f7, f8);
                            return;
                        }
                    }
                    f6 = 0.0f;
                    f7 = 1.0f;
                    f8 = 0.0f;
                    if (this.f16897b1) {
                    }
                }
            }
        } catch (Throwable th2) {
            th = th2;
        }
    }

    @Override // com.luutinhit.launcher6.core.LiquidGlassView, android.view.View
    public final void draw(Canvas canvas) {
        if (this.f16886P0) {
            return;
        }
        super.draw(canvas);
    }

    public Bitmap getBlurGlassWallpaper() {
        Bitmap i6 = this.f16887Q0.getBlurWallpaperProvider().i();
        i6.toString();
        return i6;
    }

    public Folder getFolder() {
        return this.f16888R0;
    }

    public P0 getFolderInfo() {
        return this.f16889S0;
    }

    @Override // com.luutinhit.launcher6.core.LiquidGlassView
    public int getGlassHeight() {
        RectF rectF = this.f16891V0;
        if (rectF.isEmpty()) {
            return getHeight();
        }
        return (int) rectF.height();
    }

    @Override // com.luutinhit.launcher6.core.LiquidGlassView
    public float getGlassLeft() {
        RectF rectF = this.f16891V0;
        if (rectF.isEmpty()) {
            return 0.0f;
        }
        return rectF.left;
    }

    @Override // com.luutinhit.launcher6.core.LiquidGlassView
    public float getGlassTop() {
        RectF rectF = this.f16891V0;
        if (rectF.isEmpty()) {
            return 0.0f;
        }
        return rectF.top;
    }

    @Override // com.luutinhit.launcher6.core.LiquidGlassView
    public int getGlassWidth() {
        RectF rectF = this.f16891V0;
        if (rectF.isEmpty()) {
            return getWidth();
        }
        return (int) rectF.width();
    }

    public View getIconView() {
        BubbleTextView bubbleTextView = this.f16892W0;
        if (bubbleTextView != null) {
            return bubbleTextView.getIconView();
        }
        return null;
    }

    public final void i0(Drawable drawable, int i6, boolean z5, B0 b02) {
        Objects.toString(drawable);
        Objects.toString(b02);
        N0 k02 = k0(0, null);
        float f6 = f16882o1 + 100.0f;
        this.f16892W0.getIconView().getLeft();
        this.f16892W0.getIconView().getTop();
        this.f16902g1.f17189d = drawable;
        ValueAnimator b2 = S1.b(0.0f, 1.0f);
        b2.addUpdateListener(new K0(this, z5, f6, k02, f6, (M0.f17172m / 3.0f) / M0.f17170k));
        b2.addListener(new B0.k(3, this, b02));
        b2.setDuration(i6);
        b2.start();
    }

    public final void j0() {
        this.f16894Y0 = f16883p1;
        RectF rectF = M0.f17167h;
        int x2 = (int) this.f16892W0.getIconView().getX();
        int y5 = (int) this.f16892W0.getIconView().getY();
        if (x2 == 0 && y5 == 0) {
            int i6 = f16884q1;
            if (i6 == 0 && f16885r1 == 0) {
                this.f16895Z0 = ((getWidth() - f16883p1) / 2) + M0.f17171l;
                this.f16896a1 = ((getHeight() - f16883p1) - this.f16892W0.getName().getMeasuredHeight()) + M0.f17171l;
                return;
            } else {
                this.f16895Z0 = ((i6 - f16883p1) / 2) + M0.f17171l;
                this.f16896a1 = ((f16885r1 - f16883p1) - this.f16892W0.getName().getMeasuredHeight()) + M0.f17171l;
                return;
            }
        }
        this.f16895Z0 = (int) (this.f16892W0.getIconView().getX() + M0.f17171l);
        this.f16896a1 = (int) (this.f16892W0.getIconView().getY() + M0.f17171l);
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x004d  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0054  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0117 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0131  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x0143  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void l0(Canvas canvas, N0 n02, int i6, float f6, float f7, float f8, float f9) {
        boolean z5;
        Canvas canvas2;
        boolean z6;
        Launcher launcher;
        Launcher launcher2;
        float f10;
        float f11;
        boolean z7;
        Bitmap bitmap;
        Drawable drawable = n02.f17189d;
        if (drawable == null) {
            return;
        }
        float f12 = n02.f17186a + this.f16895Z0;
        float f13 = n02.f17187b + this.f16896a1;
        boolean z8 = false;
        if (w3.M.K()) {
            if (drawable instanceof FastBitmapDrawable) {
                FastBitmapDrawable fastBitmapDrawable = (FastBitmapDrawable) drawable;
                if (fastBitmapDrawable.f16791B && (bitmap = fastBitmapDrawable.f16795F) != null && !bitmap.isRecycled()) {
                    z7 = true;
                    if (z7) {
                        z5 = true;
                    }
                }
                z7 = false;
                if (z7) {
                }
            } else {
                if (drawable instanceof C2194p) {
                    z7 = ((C2194p) drawable).f24862C;
                } else {
                    if (drawable instanceof C2192n) {
                        z7 = ((C2192n) drawable).f24815I;
                    }
                    z7 = false;
                }
                if (z7) {
                }
            }
            if (z5) {
                SparseArray sparseArray = BubbleTextView.f16569x1;
                if (AbstractC2180b.q() && (launcher2 = this.f16887Q0) != null) {
                    C1957e liquidGlassBackdropManager = launcher2.getLiquidGlassBackdropManager();
                    int d6 = Up.d(1, this.f16894Y0, n02.f17188c);
                    if (liquidGlassBackdropManager != null) {
                        if (this.f16904k1 == null) {
                            this.f16904k1 = new m3.u(getContext(), 9);
                        }
                        float scaleX = getScaleX();
                        float scaleY = getScaleY();
                        if (Math.abs(scaleX - 1.0f) <= 0.001f && Math.abs(scaleY - 1.0f) <= 0.001f) {
                            f10 = ((f12 * f8) + f6) - (f13 * f9);
                            f11 = (f13 * f8) + (f12 * f9) + f7;
                        } else {
                            float glassWidth = (getGlassWidth() * 0.5f) + getGlassLeft();
                            float glassHeight = (getGlassHeight() * 0.5f) + getGlassTop();
                            float f14 = d6 * 0.5f;
                            f10 = ((((f12 + f14) - glassWidth) * scaleX) + (f6 + glassWidth)) - f14;
                            f11 = ((((f13 + f14) - glassHeight) * scaleY) + (f7 + glassHeight)) - f14;
                        }
                        canvas2 = canvas;
                        z6 = this.f16904k1.a(canvas2, i6, f12, f13, d6, d6, f10, f11, f8, f9, liquidGlassBackdropManager);
                        canvas2.save();
                        canvas2.translate(f12, f13);
                        float f15 = n02.f17188c;
                        canvas2.scale(f15, f15);
                        Rect bounds = drawable.getBounds();
                        Rect rect = this.f16898c1;
                        rect.set(bounds);
                        int i7 = this.f16894Y0;
                        drawable.setBounds(0, 0, i7, i7);
                        if (z5 && !z6) {
                            if (!w3.M.L() || ((launcher = this.f16887Q0) != null && launcher.isDarkMode)) {
                                z8 = true;
                            }
                            w3.M.j(canvas2, this.f16894Y0, z8);
                        }
                        if (drawable instanceof FastBitmapDrawable) {
                            FastBitmapDrawable fastBitmapDrawable2 = (FastBitmapDrawable) drawable;
                            float brightness = fastBitmapDrawable2.getBrightness();
                            fastBitmapDrawable2.setBrightness(0.0f);
                            drawable.draw(canvas2);
                            fastBitmapDrawable2.setBrightness(brightness);
                        } else {
                            drawable.draw(canvas2);
                        }
                        drawable.setBounds(rect);
                        canvas2.restore();
                    }
                }
            }
            canvas2 = canvas;
            z6 = false;
            canvas2.save();
            canvas2.translate(f12, f13);
            float f152 = n02.f17188c;
            canvas2.scale(f152, f152);
            Rect bounds2 = drawable.getBounds();
            Rect rect2 = this.f16898c1;
            rect2.set(bounds2);
            int i72 = this.f16894Y0;
            drawable.setBounds(0, 0, i72, i72);
            if (z5) {
                if (!w3.M.L()) {
                }
                z8 = true;
                w3.M.j(canvas2, this.f16894Y0, z8);
            }
            if (drawable instanceof FastBitmapDrawable) {
            }
            drawable.setBounds(rect2);
            canvas2.restore();
        }
        z5 = false;
        if (z5) {
        }
        canvas2 = canvas;
        z6 = false;
        canvas2.save();
        canvas2.translate(f12, f13);
        float f1522 = n02.f17188c;
        canvas2.scale(f1522, f1522);
        Rect bounds22 = drawable.getBounds();
        Rect rect22 = this.f16898c1;
        rect22.set(bounds22);
        int i722 = this.f16894Y0;
        drawable.setBounds(0, 0, i722, i722);
        if (z5) {
        }
        if (drawable instanceof FastBitmapDrawable) {
        }
        drawable.setBounds(rect22);
        canvas2.restore();
    }

    public final void o0(C1636p0 c1636p0) {
        W2 w22;
        Objects.toString(c1636p0);
        Object obj = c1636p0.g;
        if (obj instanceof C1558c) {
            w22 = ((C1558c) obj).i();
        } else {
            w22 = (W2) obj;
        }
        W2 w23 = w22;
        Folder folder = this.f16888R0;
        if (folder.f16851T) {
            folder.f16854W = true;
        }
        p0(w23, c1636p0.f19058f, null, 1.0f, this.f16889S0.f17265B.size(), c1636p0.f19061j, c1636p0);
    }

    @Override // com.luutinhit.launcher6.core.LiquidGlassView, android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        try {
            super.onAttachedToWindow();
        } catch (Throwable unused) {
        }
        this.f16899d1 = ViewConfiguration.get(getContext()).getScaledTouchSlop();
        Launcher launcher = this.f16887Q0;
        if (launcher != null) {
            launcher.getTinyDB().k(this);
            if (Launcher.isUseLiquidGlass && getBackdropManager() == null) {
                setBackdropManager(this.f16887Q0.getLiquidGlassBackdropManager());
            }
        }
    }

    @Override // com.luutinhit.launcher6.core.LiquidGlassView, android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        Launcher launcher = this.f16887Q0;
        if (launcher != null) {
            launcher.getTinyDB().l(this);
        }
        m3.u uVar = this.f16904k1;
        if (uVar != null) {
            uVar.c();
            this.f16904k1 = null;
        }
        try {
            super.onDetachedFromWindow();
        } catch (Throwable unused) {
        }
    }

    @Override // com.luutinhit.launcher6.core.LiquidGlassView, android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z5, int i6, int i7, int i8, int i9) {
        super.onLayout(z5, i6, i7, i8, i9);
        r0();
        if (z5) {
            if (Launcher.isUseLiquidGlass) {
                G();
            } else {
                q0(0.0f);
            }
        }
    }

    @Override // android.view.View
    public final Parcelable onSaveInstanceState() {
        f16881n1 = true;
        return super.onSaveInstanceState();
    }

    @Override // android.content.SharedPreferences.OnSharedPreferenceChangeListener
    public final void onSharedPreferenceChanged(SharedPreferences sharedPreferences, String str) {
        int i6;
        int i7;
        if (sharedPreferences != null && str != null && str.equals("dark_mode")) {
            boolean z5 = sharedPreferences.getBoolean(str, false);
            Folder folder = this.f16888R0;
            if (z5) {
                i6 = R.drawable.folder_background_dark;
            } else {
                i6 = R.drawable.folder_background;
            }
            folder.setFolderBackgroundResource(i6);
            Paint paint = M0.f17168i;
            if (z5) {
                i7 = 1493172224;
            } else {
                i7 = -2132877602;
            }
            paint.setColor(i7);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:12:0x001f, code lost:
    
        if (r1 != 3) goto L17;
     */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        boolean onTouchEvent = super.onTouchEvent(motionEvent);
        if (this.U0.a(motionEvent)) {
            this.f16890T0.c();
            return true;
        }
        int action = motionEvent.getAction();
        if (action != 0) {
            if (action != 1) {
                if (action == 2) {
                    if (!f3.C(this, motionEvent.getX(), motionEvent.getY(), this.f16899d1)) {
                        this.f16890T0.c();
                    }
                }
                return onTouchEvent;
            }
            this.f16892W0.onTouchEvent(motionEvent);
            this.f16892W0.p0();
            this.f16890T0.c();
            return onTouchEvent;
        }
        this.f16890T0.e();
        return onTouchEvent;
    }

    public final void p0(W2 w22, C1632o0 c1632o0, Rect rect, float f6, int i6, n3 n3Var, C1636p0 c1636p0) {
        Rect rect2;
        float f7;
        float f8;
        Objects.toString(w22);
        Objects.toString(c1632o0);
        Objects.toString(rect);
        Objects.toString(n3Var);
        Objects.toString(c1636p0);
        w22.f18361o = -1;
        w22.f18362p = -1;
        if (c1632o0 != null) {
            DragLayer dragLayer = this.f16887Q0.getDragLayer();
            Rect rect3 = new Rect();
            dragLayer.getViewRectRelativeToSelf(c1632o0, rect3);
            if (rect == null) {
                rect2 = new Rect();
                this.f16887Q0.getWorkspace().setFinalTransitionTransform((CellLayout) getParent().getParent());
                float scaleX = getScaleX();
                float scaleY = getScaleY();
                setScaleX(1.0f);
                setScaleY(1.0f);
                f7 = dragLayer.getDescendantRectRelativeToSelf(this, rect2);
                setScaleX(scaleX);
                setScaleY(scaleY);
                Objects.toString((CellLayout) getParent().getParent());
            } else {
                rect2 = rect;
                f7 = f6;
            }
            N0 k02 = k0(Math.min(9, i6), this.f16901f1);
            this.f16901f1 = k02;
            float f9 = k02.f17186a + this.f16895Z0;
            k02.f17186a = f9;
            float f10 = k02.f17187b + this.f16896a1;
            k02.f17187b = f10;
            float f11 = (k02.f17188c * this.f16894Y0) / 2.0f;
            int[] iArr = {Math.round(f9 + f11), Math.round(f11 + f10)};
            float f12 = this.f16901f1.f17188c;
            iArr[0] = Math.round(iArr[0] * f7);
            iArr[1] = Math.round(iArr[1] * f7);
            rect2.offset(iArr[0] - (c1632o0.getMeasuredWidth() / 2), iArr[1] - (c1632o0.getMeasuredHeight() / 2));
            if (i6 < 9) {
                f8 = 0.5f;
            } else {
                f8 = 0.0f;
            }
            float f13 = f7 * f12;
            dragLayer.animateView(c1632o0, rect3, rect2, f8, 1.0f, 1.0f, f13, f13, 400, new DecelerateInterpolator(2.0f), new AccelerateInterpolator(2.0f), n3Var, 0, null);
            Objects.toString(w22);
            this.f16889S0.f(w22);
            this.h1.add(w22);
            this.f16888R0.S(w22).setVisibility(4);
            postDelayed(new RunnableC1672y1(4, this, w22), 400L);
            return;
        }
        Objects.toString(w22);
        this.f16889S0.f(w22);
    }

    public final void q0(float f6) {
        BubbleTextView bubbleTextView;
        if (Launcher.isUseLiquidGlass) {
            b0();
        } else if (this.f16900e1 && (bubbleTextView = this.f16892W0) != null) {
            CustomIconView iconView = bubbleTextView.getIconView();
            if (iconView.f19222r != null) {
                iconView.c();
            }
        }
        if (w3.M.K()) {
            SparseArray sparseArray = BubbleTextView.f16569x1;
            if (AbstractC2180b.q()) {
                if (f6 == 0.0f || AbstractC2180b.q()) {
                    invalidate();
                }
            }
        }
    }

    public final void r0() {
        int i6;
        BubbleTextView bubbleTextView = this.f16892W0;
        RectF rectF = this.f16891V0;
        if (bubbleTextView != null && bubbleTextView.getIconView() != null) {
            CustomIconView iconView = this.f16892W0.getIconView();
            int width = iconView.getWidth();
            int height = iconView.getHeight();
            if (width > 0 && height > 0) {
                float left = iconView.getLeft() + this.f16892W0.getLeft();
                float top = iconView.getTop() + this.f16892W0.getTop();
                rectF.set(left, top, width + left, height + top);
                return;
            }
        }
        int i7 = f16883p1;
        if (i7 <= 0) {
            Launcher launcher = this.f16887Q0;
            if (launcher != null) {
                i7 = launcher.getDeviceProfile().f17776G;
            } else {
                i7 = 0;
            }
        }
        int width2 = getWidth();
        if (width2 <= 0 && (i6 = f16884q1) > 0) {
            width2 = i6;
        }
        if (i7 > 0 && width2 > 0) {
            float f6 = (width2 - i7) / 2.0f;
            float paddingTop = getPaddingTop();
            float f7 = i7;
            rectF.set(f6, paddingTop, f6 + f7, f7 + paddingTop);
        }
    }

    public final boolean s0(AbstractC1584i1 abstractC1584i1) {
        Objects.toString(abstractC1584i1);
        int i6 = abstractC1584i1.f18358l;
        if (i6 == 0 || i6 == 1) {
            this.f16888R0.f16875u.getClass();
            P0 p02 = this.f16889S0;
            if (abstractC1584i1 != p02 && !p02.f17266C) {
                return true;
            }
            return false;
        }
        return false;
    }

    @Override // m3.InterfaceC1961i
    public void setSuppressDrawForCapture(boolean z5) {
        this.f16886P0 = z5;
    }

    public void setTextColor(int i6) {
        this.f16892W0.setTextColor(i6);
    }

    public void setTextVisible(boolean z5) {
        this.f16892W0.setTextVisibility(z5);
    }

    @Override // android.view.View
    public void setVisibility(int i6) {
        super.setVisibility(i6);
    }

    public void setVisibilityGlassBackground(boolean z5) {
        BubbleTextView bubbleTextView;
        if (!Launcher.isUseLiquidGlass && (bubbleTextView = this.f16892W0) != null && bubbleTextView.getIconView() != null) {
            if (z5) {
                CustomIconView iconView = this.f16892W0.getIconView();
                if (iconView.f19222r != null) {
                    Drawable background = iconView.getBackground();
                    SharedPreferencesOnSharedPreferenceChangeListenerC1888a sharedPreferencesOnSharedPreferenceChangeListenerC1888a = iconView.f19222r;
                    if (background != sharedPreferencesOnSharedPreferenceChangeListenerC1888a) {
                        iconView.setBackground(sharedPreferencesOnSharedPreferenceChangeListenerC1888a);
                    }
                    if (iconView.f19220p) {
                        SharedPreferencesOnSharedPreferenceChangeListenerC1888a sharedPreferencesOnSharedPreferenceChangeListenerC1888a2 = iconView.f19222r;
                        sharedPreferencesOnSharedPreferenceChangeListenerC1888a2.f22289p.b(sharedPreferencesOnSharedPreferenceChangeListenerC1888a2);
                    }
                    iconView.f19225u = Integer.MIN_VALUE;
                    iconView.f19226v = Integer.MIN_VALUE;
                    iconView.c();
                    return;
                }
                iconView.g();
                return;
            }
            this.f16892W0.getIconView().setBackgroundResource(R.drawable.icon_folder_background);
        }
    }

    @Override // com.luutinhit.launcher6.O0
    public final void v() {
        invalidate();
        requestLayout();
    }

    @Override // com.luutinhit.launcher6.O0
    public final void y(W2 w22) {
        Objects.toString(w22);
        invalidate();
        requestLayout();
    }
}
