package com.luutinhit.launcher6;

import android.content.ContentValues;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Point;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Bundle;
import android.os.HandlerThread;
import android.text.Selection;
import android.util.AttributeSet;
import android.util.SparseArray;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityManager;
import android.view.animation.DecelerateInterpolator;
import android.view.inputmethod.InputMethodManager;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.google.android.renderscript.R;
import com.luutinhit.launcher6.DragLayer;
import com.luutinhit.launcher6.core.LiquidGlassView;
import g3.InterfaceC1770c;
import java.util.ArrayList;
import java.util.Objects;
import m3.C1957e;
import m3.C1963k;
import m3.InterfaceC1961i;
import w3.AbstractC2180b;

/* loaded from: classes.dex */
public class Folder extends LinearLayout implements InterfaceC1624m0, View.OnClickListener, View.OnLongClickListener, InterfaceC1640q0, O0, TextView.OnEditorActionListener, View.OnFocusChangeListener, InterfaceC1559c0, b3, InterfaceC1770c, X2, InterfaceC1961i {

    /* renamed from: l0, reason: collision with root package name */
    public static String f16829l0;

    /* renamed from: m0, reason: collision with root package name */
    public static String f16830m0;

    /* renamed from: n0, reason: collision with root package name */
    public static final B.j f16831n0 = new B.j(6);

    /* renamed from: A, reason: collision with root package name */
    public int f16832A;

    /* renamed from: B, reason: collision with root package name */
    public int f16833B;

    /* renamed from: C, reason: collision with root package name */
    public boolean f16834C;

    /* renamed from: D, reason: collision with root package name */
    public boolean f16835D;

    /* renamed from: E, reason: collision with root package name */
    public final H0 f16836E;

    /* renamed from: F, reason: collision with root package name */
    public final float f16837F;

    /* renamed from: G, reason: collision with root package name */
    public final C0 f16838G;

    /* renamed from: H, reason: collision with root package name */
    public final A0 f16839H;

    /* renamed from: I, reason: collision with root package name */
    public ExtendedEditText f16840I;

    /* renamed from: J, reason: collision with root package name */
    public int f16841J;

    /* renamed from: K, reason: collision with root package name */
    public int f16842K;

    /* renamed from: L, reason: collision with root package name */
    public int f16843L;

    /* renamed from: M, reason: collision with root package name */
    public int f16844M;

    /* renamed from: N, reason: collision with root package name */
    public boolean f16845N;

    /* renamed from: O, reason: collision with root package name */
    public boolean f16846O;

    /* renamed from: P, reason: collision with root package name */
    public W2 f16847P;

    /* renamed from: Q, reason: collision with root package name */
    public View f16848Q;

    /* renamed from: R, reason: collision with root package name */
    public boolean f16849R;

    /* renamed from: S, reason: collision with root package name */
    public boolean f16850S;

    /* renamed from: T, reason: collision with root package name */
    public boolean f16851T;

    /* renamed from: U, reason: collision with root package name */
    public boolean f16852U;

    /* renamed from: V, reason: collision with root package name */
    public boolean f16853V;

    /* renamed from: W, reason: collision with root package name */
    public boolean f16854W;

    /* renamed from: a0, reason: collision with root package name */
    public boolean f16855a0;

    /* renamed from: b0, reason: collision with root package name */
    public boolean f16856b0;

    /* renamed from: c0, reason: collision with root package name */
    public boolean f16857c0;

    /* renamed from: d0, reason: collision with root package name */
    public E0 f16858d0;

    /* renamed from: e0, reason: collision with root package name */
    public boolean f16859e0;
    public boolean f0;

    /* renamed from: g0, reason: collision with root package name */
    public int f16860g0;

    /* renamed from: h0, reason: collision with root package name */
    public int f16861h0;

    /* renamed from: i0, reason: collision with root package name */
    public int f16862i0;

    /* renamed from: j0, reason: collision with root package name */
    public final C0 f16863j0;

    /* renamed from: k, reason: collision with root package name */
    public final RunnableC1550a f16864k;

    /* renamed from: k0, reason: collision with root package name */
    public final C0 f16865k0;

    /* renamed from: l, reason: collision with root package name */
    public final RunnableC1550a f16866l;

    /* renamed from: m, reason: collision with root package name */
    public final RunnableC1550a f16867m;

    /* renamed from: n, reason: collision with root package name */
    public final RunnableC1550a f16868n;

    /* renamed from: o, reason: collision with root package name */
    public final ArrayList f16869o;

    /* renamed from: p, reason: collision with root package name */
    public final InputMethodManager f16870p;

    /* renamed from: q, reason: collision with root package name */
    public final Launcher f16871q;

    /* renamed from: r, reason: collision with root package name */
    public C1563d0 f16872r;

    /* renamed from: s, reason: collision with root package name */
    public P0 f16873s;

    /* renamed from: t, reason: collision with root package name */
    public FolderIcon f16874t;

    /* renamed from: u, reason: collision with root package name */
    public FolderPagedView f16875u;

    /* renamed from: v, reason: collision with root package name */
    public LiquidGlassView f16876v;

    /* renamed from: w, reason: collision with root package name */
    public View f16877w;

    /* renamed from: x, reason: collision with root package name */
    public C1957e f16878x;

    /* renamed from: y, reason: collision with root package name */
    public C1963k f16879y;

    /* renamed from: z, reason: collision with root package name */
    public Bitmap f16880z;

    public Folder(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f16864k = new RunnableC1550a();
        this.f16866l = new RunnableC1550a();
        this.f16867m = new RunnableC1550a();
        this.f16868n = new RunnableC1550a();
        this.f16869o = new ArrayList();
        this.f16832A = 0;
        this.f16833B = 0;
        this.f16834C = false;
        this.f16835D = false;
        this.f16838G = new C0(this, 0);
        this.f16839H = new A0(this);
        this.f16844M = -1;
        this.f16845N = false;
        this.f16846O = false;
        this.f16850S = false;
        this.f16851T = false;
        this.f16852U = false;
        this.f16853V = false;
        this.f16854W = false;
        this.f16855a0 = false;
        this.f16857c0 = false;
        this.f16861h0 = -1;
        this.f16862i0 = -1;
        this.f16863j0 = new C0(this, 2);
        this.f16865k0 = new C0(this, 3);
        setAlwaysDrawnWithCacheEnabled(false);
        setClipChildren(false);
        setClipToPadding(false);
        this.f16870p = (InputMethodManager) getContext().getSystemService("input_method");
        Resources resources = getResources();
        float f6 = resources.getDisplayMetrics().density;
        this.f16837F = 5.5f * f6;
        this.f16836E = new H0(this, 24.0f * f6, f6);
        if (f16829l0 == null) {
            f16829l0 = resources.getString(R.string.folder_name);
        }
        if (f16830m0 == null) {
            f16830m0 = resources.getString(R.string.folder_hint_text);
        }
        this.f16871q = (Launcher) context;
        setFocusableInTouchMode(true);
    }

    @Override // com.luutinhit.launcher6.O0
    public final void A(W2 w22) {
        this.f16846O = true;
        if (w22 != this.f16847P) {
            View S5 = S(w22);
            S5.clearAnimation();
            FolderPagedView folderPagedView = this.f16875u;
            for (int childCount = folderPagedView.getChildCount() - 1; childCount >= 0; childCount--) {
                ((CellLayout) folderPagedView.getChildAt(childCount)).removeView(S5);
            }
            if (this.f16844M == 1) {
                this.f16845N = true;
            } else {
                V();
            }
            if (getItemCount() <= 1) {
                if (this.f16873s.f17266C) {
                    this.f16871q.closeFolder(this, true);
                } else {
                    Y();
                }
            }
        }
    }

    @Override // com.luutinhit.launcher6.InterfaceC1640q0
    public final void B(C1636p0 c1636p0) {
        if (!c1636p0.e) {
            C0 c02 = this.f16865k0;
            RunnableC1550a runnableC1550a = this.f16866l;
            runnableC1550a.f17546n = c02;
            runnableC1550a.b(400L);
        }
        this.f16864k.a();
        this.f16867m.a();
        this.f16868n.a();
        if (this.f16861h0 != -1) {
            FolderPagedView folderPagedView = this.f16875u;
            if (folderPagedView.getScrollX() != folderPagedView.O(folderPagedView.getNextPage())) {
                folderPagedView.n0(folderPagedView.getNextPage());
            }
            this.f16861h0 = -1;
        }
    }

    @Override // com.luutinhit.launcher6.InterfaceC1559c0
    public final void C() {
        if (this.f16849R && this.f16851T) {
            M();
        }
        this.f16872r.f17979m.remove(this);
    }

    @Override // com.luutinhit.launcher6.X2
    public final void D(View view, Bundle bundle) {
        e5.b.E(this.f16874t, bundle);
        bundle.putString("sub_container", "folder");
        bundle.putInt("sub_container_page", this.f16875u.getCurrentPage());
    }

    @Override // com.luutinhit.launcher6.InterfaceC1624m0
    public final void F(View view, C1636p0 c1636p0, boolean z5) {
        boolean z6;
        boolean z7;
        View A02;
        if (this.f16859e0) {
            this.f16858d0 = new E0(this, view, c1636p0, z5, 0);
            return;
        }
        if (this.f16858d0 != null) {
            z6 = true;
        } else {
            z6 = false;
        }
        if (z5 && (!z6 || this.f0)) {
            z7 = true;
        } else {
            z7 = false;
        }
        if (z7) {
            if (this.f16852U && !this.f16854W && view != this) {
                Y();
            }
        } else {
            W2 w22 = (W2) c1636p0.g;
            View view2 = this.f16848Q;
            if (view2 != null && view2.getTag() == w22) {
                A02 = this.f16848Q;
            } else {
                A02 = this.f16875u.A0(w22);
            }
            ArrayList<View> itemsInReadingOrder = getItemsInReadingOrder();
            itemsInReadingOrder.add(w22.f18367u, A02);
            this.f16875u.y0(itemsInReadingOrder.size(), itemsInReadingOrder, true);
            this.f16846O = true;
            this.f16850S = true;
            this.f16874t.o0(c1636p0);
            this.f16850S = false;
        }
        if (view != this) {
            RunnableC1550a runnableC1550a = this.f16866l;
            if (runnableC1550a.f17547o) {
                runnableC1550a.a();
                if (!z7) {
                    this.f16853V = true;
                }
                this.f16868n.a();
                M();
            }
        }
        this.f16852U = false;
        this.f16851T = false;
        this.f16854W = false;
        this.f16847P = null;
        this.f16848Q = null;
        this.f16850S = false;
        e0();
        if (getItemCount() <= this.f16875u.f16911E0) {
            this.f16873s.h(4, this.f16871q, false);
        }
    }

    public final boolean G(View view, boolean z5) {
        try {
            Object tag = view.getTag();
            if (tag instanceof W2) {
                W2 w22 = (W2) tag;
                if (!view.isInTouchMode()) {
                    return false;
                }
                this.f16871q.getWorkspace().A0(view, new Point(), this, z5);
                this.f16847P = w22;
                this.f16843L = w22.f18367u;
                this.f16848Q = view;
                FolderPagedView folderPagedView = this.f16875u;
                for (int childCount = folderPagedView.getChildCount() - 1; childCount >= 0; childCount--) {
                    ((CellLayout) folderPagedView.getChildAt(childCount)).removeView(view);
                }
                this.f16873s.g(this.f16847P);
                this.f16851T = true;
                this.f16854W = false;
                return true;
            }
        } catch (Throwable th) {
            th.getMessage();
        }
        return true;
    }

    public final void H(C1957e c1957e) {
        if (this.f16875u != null) {
            SparseArray sparseArray = BubbleTextView.f16569x1;
            if (AbstractC2180b.q()) {
                int childCount = this.f16875u.getChildCount();
                for (int i6 = 0; i6 < childCount; i6++) {
                    CellLayout cellLayout = (CellLayout) this.f16875u.getChildAt(i6);
                    if (cellLayout != null && cellLayout.getShortcutsAndWidgets() != null) {
                        V2 shortcutsAndWidgets = cellLayout.getShortcutsAndWidgets();
                        int childCount2 = shortcutsAndWidgets.getChildCount();
                        for (int i7 = 0; i7 < childCount2; i7++) {
                            View childAt = shortcutsAndWidgets.getChildAt(i7);
                            if (childAt instanceof BubbleTextView) {
                                ((BubbleTextView) childAt).setBackdropManager(c1957e);
                            }
                        }
                    }
                }
            }
        }
    }

    /* JADX WARN: Can't wrap try/catch for region: R(18:1|2|3|(2:5|(13:7|8|(1:10)|12|13|(2:15|(6:17|18|(1:20)|21|22|23))|26|(1:28)(1:29)|18|(0)|21|22|23))|(1:32)(1:36)|(1:34)(1:35)|8|(0)|12|13|(0)|26|(0)(0)|18|(0)|21|22|23) */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x00cf, code lost:
    
        r0 = getResources().getDimensionPixelSize(com.google.android.renderscript.R.dimen.folder_padding_top);
     */
    /* JADX WARN: Removed duplicated region for block: B:10:0x0070 A[Catch: all -> 0x0079, TRY_LEAVE, TryCatch #0 {all -> 0x0079, blocks: (B:3:0x003c, B:5:0x0044, B:7:0x004c, B:8:0x006a, B:10:0x0070, B:32:0x0053, B:34:0x005b, B:35:0x0060), top: B:2:0x003c }] */
    /* JADX WARN: Removed duplicated region for block: B:15:0x0090 A[Catch: all -> 0x00cf, TryCatch #1 {all -> 0x00cf, blocks: (B:13:0x0084, B:15:0x0090, B:17:0x0098, B:18:0x00b2, B:20:0x00bf, B:21:0x00c1, B:26:0x009d, B:28:0x00a3, B:29:0x00a8), top: B:12:0x0084 }] */
    /* JADX WARN: Removed duplicated region for block: B:20:0x00bf A[Catch: all -> 0x00cf, TryCatch #1 {all -> 0x00cf, blocks: (B:13:0x0084, B:15:0x0090, B:17:0x0098, B:18:0x00b2, B:20:0x00bf, B:21:0x00c1, B:26:0x009d, B:28:0x00a3, B:29:0x00a8), top: B:12:0x0084 }] */
    /* JADX WARN: Removed duplicated region for block: B:28:0x00a3 A[Catch: all -> 0x00cf, TryCatch #1 {all -> 0x00cf, blocks: (B:13:0x0084, B:15:0x0090, B:17:0x0098, B:18:0x00b2, B:20:0x00bf, B:21:0x00c1, B:26:0x009d, B:28:0x00a3, B:29:0x00a8), top: B:12:0x0084 }] */
    /* JADX WARN: Removed duplicated region for block: B:29:0x00a8 A[Catch: all -> 0x00cf, TryCatch #1 {all -> 0x00cf, blocks: (B:13:0x0084, B:15:0x0090, B:17:0x0098, B:18:0x00b2, B:20:0x00bf, B:21:0x00c1, B:26:0x009d, B:28:0x00a3, B:29:0x00a8), top: B:12:0x0084 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void I() {
        int dimensionPixelSize;
        C1555b0 deviceProfile;
        Object parent;
        C1555b0 deviceProfile2;
        int i6;
        Object parent2;
        C1555b0 c1555b0;
        int i7;
        Launcher launcher = this.f16871q;
        DragLayer.LayoutParams layoutParams = (DragLayer.LayoutParams) getLayoutParams();
        int measuredHeight = this.f16840I.getMeasuredHeight() + getResources().getDimensionPixelSize(R.dimen.folder_name_margin_bottom);
        int desiredWidth = this.f16875u.getDesiredWidth() + getPaddingRight() + getPaddingLeft();
        int desiredHeight = this.f16875u.getDesiredHeight() + getPaddingBottom() + getPaddingTop() + measuredHeight;
        int i8 = 0;
        try {
            parent2 = getParent();
        } catch (Throwable unused) {
            dimensionPixelSize = getResources().getDimensionPixelSize(R.dimen.folder_padding_start);
        }
        if (parent2 instanceof View) {
            View view = (View) parent2;
            if (view.getWidth() > 0) {
                i7 = view.getWidth();
                int i9 = i7 - desiredWidth;
                dimensionPixelSize = i9 / 2;
                if (desiredWidth <= i7) {
                    dimensionPixelSize = Math.max(0, Math.min(dimensionPixelSize, i9));
                }
                deviceProfile = launcher.getDeviceProfile();
                parent = getParent();
                if (parent instanceof View) {
                    View view2 = (View) parent;
                    if (view2.getHeight() > 0) {
                        i6 = view2.getHeight();
                        int desiredHeight2 = ((i6 - this.f16875u.getDesiredHeight()) / 2) - measuredHeight;
                        if (deviceProfile != null) {
                            i8 = deviceProfile.f17813k;
                        }
                        int dimensionPixelSize2 = Math.max(i8, Math.min(desiredHeight2, Math.max(i8, i6 - desiredHeight)));
                        setPivotX(desiredWidth * 0.5f);
                        setPivotY(desiredHeight * 0.5f);
                        setScaleX(1.0f);
                        setScaleY(1.0f);
                        setTranslationX(0.0f);
                        setTranslationY(0.0f);
                        ((FrameLayout.LayoutParams) layoutParams).width = desiredWidth;
                        ((FrameLayout.LayoutParams) layoutParams).height = desiredHeight;
                        layoutParams.f16728b = dimensionPixelSize;
                        layoutParams.f16729c = dimensionPixelSize2;
                    }
                }
                deviceProfile2 = launcher.getDeviceProfile();
                if (deviceProfile2 == null) {
                    i6 = deviceProfile2.e();
                } else {
                    i6 = getResources().getDisplayMetrics().heightPixels;
                }
                int desiredHeight22 = ((i6 - this.f16875u.getDesiredHeight()) / 2) - measuredHeight;
                if (deviceProfile != null) {
                }
                int dimensionPixelSize22 = Math.max(i8, Math.min(desiredHeight22, Math.max(i8, i6 - desiredHeight)));
                setPivotX(desiredWidth * 0.5f);
                setPivotY(desiredHeight * 0.5f);
                setScaleX(1.0f);
                setScaleY(1.0f);
                setTranslationX(0.0f);
                setTranslationY(0.0f);
                ((FrameLayout.LayoutParams) layoutParams).width = desiredWidth;
                ((FrameLayout.LayoutParams) layoutParams).height = desiredHeight;
                layoutParams.f16728b = dimensionPixelSize;
                layoutParams.f16729c = dimensionPixelSize22;
            }
        }
        if (launcher != null) {
            c1555b0 = launcher.getDeviceProfile();
        } else {
            c1555b0 = null;
        }
        if (c1555b0 != null) {
            i7 = c1555b0.f();
        } else {
            i7 = getResources().getDisplayMetrics().widthPixels;
        }
        int i92 = i7 - desiredWidth;
        dimensionPixelSize = i92 / 2;
        if (desiredWidth <= i7) {
        }
        deviceProfile = launcher.getDeviceProfile();
        parent = getParent();
        if (parent instanceof View) {
        }
        deviceProfile2 = launcher.getDeviceProfile();
        if (deviceProfile2 == null) {
        }
        int desiredHeight222 = ((i6 - this.f16875u.getDesiredHeight()) / 2) - measuredHeight;
        if (deviceProfile != null) {
        }
        int dimensionPixelSize222 = Math.max(i8, Math.min(desiredHeight222, Math.max(i8, i6 - desiredHeight)));
        setPivotX(desiredWidth * 0.5f);
        setPivotY(desiredHeight * 0.5f);
        setScaleX(1.0f);
        setScaleY(1.0f);
        setTranslationX(0.0f);
        setTranslationY(0.0f);
        ((FrameLayout.LayoutParams) layoutParams).width = desiredWidth;
        ((FrameLayout.LayoutParams) layoutParams).height = desiredHeight;
        layoutParams.f16728b = dimensionPixelSize;
        layoutParams.f16729c = dimensionPixelSize222;
    }

    public final void J() {
        if (this.f16871q != null && this.f16857c0) {
            try {
                this.f16875u.getChildCount();
                for (int i6 = 0; i6 < this.f16875u.getChildCount(); i6++) {
                    ((CellLayout) this.f16875u.getChildAt(i6)).getShortcutsAndWidgets().a();
                }
                this.f16857c0 = false;
            } catch (Throwable th) {
                th.getMessage();
            }
        }
    }

    public final void K(boolean z5) {
        FolderIcon folderIcon;
        H0 h02 = this.f16836E;
        h02.k();
        h02.d();
        h02.e();
        h02.i();
        h02.q(false);
        h02.p(false);
        h02.n();
        h02.m(true);
        h02.j(true);
        h02.f16973V = 0.0f;
        Folder folder = h02.f16966O0;
        folder.setScaleX(1.0f);
        folder.setScaleY(1.0f);
        folder.setTranslationX(0.0f);
        folder.setTranslationY(0.0f);
        folder.setAlpha(1.0f);
        LiquidGlassView liquidGlassView = folder.f16876v;
        if (liquidGlassView != null) {
            liquidGlassView.setScaleX(1.0f);
            folder.f16876v.setScaleY(1.0f);
            folder.f16876v.setTranslationX(0.0f);
            folder.f16876v.setTranslationY(0.0f);
            folder.f16876v.setAlpha(1.0f);
            folder.f16876v.q();
        }
        FolderPagedView folderPagedView = folder.f16875u;
        if (folderPagedView != null) {
            folderPagedView.setAlpha(1.0f);
        }
        ExtendedEditText extendedEditText = folder.f16840I;
        if (extendedEditText != null) {
            extendedEditText.setAlpha(1.0f);
            folder.f16840I.setTranslationY(0.0f);
        }
        View view = folder.f16877w;
        if (view != null) {
            view.setAlpha(1.0f);
        }
        h02.f16963N = false;
        h02.f16959L = false;
        h02.f16976Y = false;
        h02.f16975X = -1.0f;
        J();
        N();
        b0();
        DragLayer dragLayer = (DragLayer) getParent();
        if (dragLayer != null) {
            dragLayer.removeView(this);
        }
        this.f16872r.f17978l.remove(this);
        clearFocus();
        if (z5 && (folderIcon = this.f16874t) != null) {
            folderIcon.requestFocus();
        }
        if (this.f16845N) {
            V();
            this.f16845N = false;
        }
        if (getItemCount() <= 1) {
            boolean z6 = this.f16851T;
            if (!z6 && !this.f16853V) {
                Y();
            } else if (z6) {
                this.f16852U = true;
            }
        }
        this.f16853V = false;
        this.f16847P = null;
        this.f16848Q = null;
        this.f16850S = false;
        this.f16849R = false;
        Launcher launcher = this.f16871q;
        if (launcher != null) {
            launcher.onFolderCloseAnimationFinished();
        }
        this.f16844M = 0;
    }

    public final void L(ArrayList arrayList) {
        if (this.f16875u != null) {
            for (int i6 = 0; i6 < this.f16875u.getChildCount(); i6++) {
                try {
                    CellLayout cellLayout = (CellLayout) this.f16875u.getChildAt(i6);
                    if (cellLayout != null && cellLayout.getShortcutsAndWidgets() != null) {
                        cellLayout.getShortcutsAndWidgets().b(arrayList);
                    }
                } catch (Throwable th) {
                    th.getMessage();
                    return;
                }
            }
        }
    }

    public final void M() {
        if (this.f16873s.f17266C) {
            this.f16871q.closeFolder();
            this.f16845N = true;
        } else {
            if (this.f16844M == 1) {
                this.f16845N = true;
                return;
            }
            V();
            this.f16847P = null;
            this.f16848Q = null;
            this.f16850S = false;
            this.f16849R = false;
        }
    }

    public final void N() {
        this.f16835D = false;
        Bitmap bitmap = this.f16880z;
        if (bitmap != null && !bitmap.isRecycled()) {
            this.f16880z.recycle();
        }
        this.f16880z = null;
        this.f16832A = 0;
        this.f16833B = 0;
        X();
        if (this.f16875u != null) {
            SparseArray sparseArray = BubbleTextView.f16569x1;
            if (AbstractC2180b.q()) {
                int childCount = this.f16875u.getChildCount();
                for (int i6 = 0; i6 < childCount; i6++) {
                    CellLayout cellLayout = (CellLayout) this.f16875u.getChildAt(i6);
                    if (cellLayout != null && cellLayout.getShortcutsAndWidgets() != null) {
                        V2 shortcutsAndWidgets = cellLayout.getShortcutsAndWidgets();
                        int childCount2 = shortcutsAndWidgets.getChildCount();
                        for (int i7 = 0; i7 < childCount2; i7++) {
                            View childAt = shortcutsAndWidgets.getChildAt(i7);
                            if (childAt instanceof BubbleTextView) {
                                ((BubbleTextView) childAt).setLiveBackdropSource(null);
                            }
                        }
                    }
                }
            }
        }
        LiquidGlassView liquidGlassView = this.f16876v;
        if (liquidGlassView != null) {
            liquidGlassView.setLiveBackdropSource(null);
            this.f16876v.q();
        }
        FolderIcon folderIcon = this.f16874t;
        if (folderIcon != null) {
            folderIcon.q();
        }
        Launcher launcher = this.f16871q;
        if (launcher != null && launcher.getDragLayer() != null) {
            DragLayer dragLayer = launcher.getDragLayer();
            if (dragLayer.isBackdropTarget(this)) {
                dragLayer.setFolderBackdropFrozen(false);
                dragLayer.setFolderBackdropCapture(this, null, false, null);
            }
        }
        C1963k c1963k = this.f16879y;
        if (c1963k != null) {
            c1963k.a();
            this.f16879y = null;
        }
    }

    public final void O() {
        this.f16870p.hideSoftInputFromWindow(getWindowToken(), 0);
        P();
    }

    public final void P() {
        this.f16840I.setHint(f16830m0);
        String obj = this.f16840I.getText().toString();
        P0 p02 = this.f16873s;
        p02.f18371y = obj;
        int i6 = 0;
        while (true) {
            ArrayList arrayList = p02.f17267D;
            if (i6 < arrayList.size()) {
                ((O0) arrayList.get(i6)).a(obj);
                i6++;
            } else {
                LauncherModel.G(this.f16871q, this.f16873s);
                c0(String.format(getContext().getString(R.string.folder_renamed), obj));
                this.f16840I.clearFocus();
                Selection.setSelection(this.f16840I.getText(), 0, 0);
                this.f16855a0 = false;
                return;
            }
        }
    }

    public final int R(C1636p0 c1636p0, float[] fArr) {
        float[] a6 = c1636p0.a(fArr);
        FolderPagedView folderPagedView = this.f16875u;
        int paddingLeft = ((int) a6[0]) - getPaddingLeft();
        int paddingTop = ((int) a6[1]) - getPaddingTop();
        int nextPage = folderPagedView.getNextPage();
        CellLayout cellLayout = (CellLayout) folderPagedView.getChildAt(nextPage);
        int[] iArr = FolderPagedView.f16906M0;
        cellLayout.r(paddingLeft, paddingTop, 1, 1, 1, 1, false, iArr, null);
        if (folderPagedView.f16915I0.getLayoutDirection() == 1) {
            iArr[0] = (cellLayout.getCountX() - iArr[0]) - 1;
        }
        return Math.min(folderPagedView.f16912F0 - 1, (iArr[1] * folderPagedView.f16913G0) + (nextPage * folderPagedView.f16911E0) + iArr[0]);
    }

    public final View S(W2 w22) {
        boolean z5;
        FolderPagedView folderPagedView = this.f16875u;
        for (int i6 = 0; i6 < folderPagedView.getChildCount(); i6++) {
            CellLayout cellLayout = (CellLayout) folderPagedView.getChildAt(i6);
            for (int i7 = 0; i7 < cellLayout.getCountY(); i7++) {
                for (int i8 = 0; i8 < cellLayout.getCountX(); i8++) {
                    View e = cellLayout.f16637M.e(i8, i7);
                    if (e != null) {
                        if (((AbstractC1584i1) e.getTag()) == w22) {
                            z5 = true;
                        } else {
                            z5 = false;
                        }
                        if (z5) {
                            return e;
                        }
                    }
                }
            }
        }
        return null;
    }

    public final void T(C1636p0 c1636p0) {
        boolean z5;
        boolean z6;
        if (!this.f16868n.f17547o) {
            float[] fArr = new float[2];
            int R5 = R(c1636p0, fArr);
            this.f16841J = R5;
            if (R5 != this.f16842K) {
                RunnableC1550a runnableC1550a = this.f16864k;
                runnableC1550a.a();
                runnableC1550a.f17546n = this.f16863j0;
                runnableC1550a.b(250L);
                this.f16842K = this.f16841J;
                I2.D d6 = c1636p0.f19064m;
                if (d6 != null) {
                    d6.a(getContext().getString(R.string.move_to_position, String.valueOf(this.f16841J + 1)));
                }
            }
            float f6 = fArr[0];
            int nextPage = this.f16875u.getNextPage();
            float cellWidth = this.f16875u.getCurrentCellLayout().getCellWidth() * 0.45f;
            if (f6 < cellWidth) {
                z5 = true;
            } else {
                z5 = false;
            }
            if (f6 > getWidth() - cellWidth) {
                z6 = true;
            } else {
                z6 = false;
            }
            if (nextPage > 0 && (!this.f16875u.f16919y0 ? z5 : z6)) {
                d0(0, c1636p0);
                return;
            }
            if (nextPage < this.f16875u.getPageCount() - 1 && (!this.f16875u.f16919y0 ? z6 : z5)) {
                d0(1, c1636p0);
                return;
            }
            this.f16867m.a();
            if (this.f16861h0 != -1) {
                FolderPagedView folderPagedView = this.f16875u;
                if (folderPagedView.getScrollX() != folderPagedView.O(folderPagedView.getNextPage())) {
                    folderPagedView.n0(folderPagedView.getNextPage());
                }
                this.f16861h0 = -1;
            }
        }
    }

    public final void U() {
        try {
            this.f16871q.isShaking();
            this.f16875u.getChildCount();
            this.f16857c0 = true;
            for (int i6 = 0; i6 < this.f16875u.getChildCount(); i6++) {
                ((CellLayout) this.f16875u.getChildAt(i6)).getShortcutsAndWidgets().p();
            }
        } catch (Throwable th) {
            th.getMessage();
        }
    }

    public final void V() {
        ArrayList<View> itemsInReadingOrder = getItemsInReadingOrder();
        this.f16875u.y0(Math.max(-1, itemsInReadingOrder.size()), itemsInReadingOrder, true);
        this.f16846O = true;
    }

    public final void W() {
        try {
            if (this.f16875u != null) {
                for (int i6 = 0; i6 < this.f16875u.getChildCount(); i6++) {
                    CellLayout cellLayout = (CellLayout) this.f16875u.getChildAt(i6);
                    if (cellLayout != null && cellLayout.getShortcutsAndWidgets() != null) {
                        cellLayout.getShortcutsAndWidgets().m();
                    }
                }
            }
        } catch (Throwable th) {
            th.getMessage();
        }
    }

    public final void X() {
        C1957e c1957e;
        if (this.f16878x != null) {
            Launcher launcher = this.f16871q;
            if (launcher != null) {
                c1957e = launcher.getLiquidGlassBackdropManager();
            } else {
                c1957e = null;
            }
            H(c1957e);
            this.f16878x.f(null, 0, 0, 0, 0);
            this.f16878x.e(true);
        }
    }

    public final void Y() {
        B0 b02 = new B0(this, 2);
        View lastItem = this.f16875u.getLastItem();
        if (lastItem != null) {
            FolderIcon folderIcon = this.f16874t;
            folderIcon.getClass();
            Objects.toString(lastItem);
            Objects.toString(b02);
            Drawable n02 = FolderIcon.n0((BubbleTextView) lastItem);
            n02.getIntrinsicWidth();
            lastItem.getMeasuredWidth();
            folderIcon.j0();
            folderIcon.i0(n02, 200, true, b02);
        } else {
            b02.run();
        }
        this.f16856b0 = true;
    }

    public final Bitmap Z() {
        Launcher launcher = this.f16871q;
        if (launcher == null) {
            return null;
        }
        Bitmap blurGlassWallpaper = launcher.getBlurGlassWallpaper();
        if (blurGlassWallpaper != null && !blurGlassWallpaper.isRecycled()) {
            return blurGlassWallpaper;
        }
        if (this.f16871q.getBlurWallpaperProvider() == null) {
            return null;
        }
        return this.f16871q.getBlurWallpaperProvider().g;
    }

    public final void a0() {
        Launcher launcher;
        A0 a02;
        LiquidGlassView liquidGlassView;
        int i6 = Build.VERSION.SDK_INT;
        if (i6 >= 31 && isAttachedToWindow() && (launcher = this.f16871q) != null && launcher.getDragLayer() != null) {
            if (i6 >= 33 && Launcher.isUseLiquidGlass) {
                a02 = this.f16839H;
            } else {
                a02 = null;
            }
            this.f16871q.getDragLayer().setFolderBackdropCapture(this, this.f16874t, true, a02);
            if (this.f16871q.getBlurBackground() != null) {
                this.f16871q.getBlurBackground().H();
            }
            if (Launcher.isUseLiquidGlass && (liquidGlassView = this.f16876v) != null) {
                liquidGlassView.invalidate();
            }
        }
    }

    @Override // com.luutinhit.launcher6.InterfaceC1640q0
    public final void b(C1636p0 c1636p0) {
        this.f16842K = -1;
        this.f16866l.a();
        this.f16860g0 = (c1636p0.f19058f.getDragRegionWidth() / 2) - c1636p0.f19056c;
    }

    public final void b0() {
        FolderIcon folderIcon = this.f16874t;
        if (folderIcon != null) {
            if (folderIcon.getParent() != null) {
                ViewParent parent = this.f16874t.getParent().getParent();
                if (parent instanceof CellLayout) {
                    CellLayout cellLayout = (CellLayout) parent;
                    int[] iArr = cellLayout.f16626B;
                    iArr[0] = -1;
                    iArr[1] = -1;
                    cellLayout.invalidate();
                }
            }
            this.f16874t.setScaleX(1.0f);
            this.f16874t.setScaleY(1.0f);
            this.f16874t.setTranslationX(0.0f);
            this.f16874t.setTranslationY(0.0f);
            this.f16874t.setAlpha(1.0f);
            BubbleTextView bubbleTextView = this.f16874t.f16892W0;
            if (bubbleTextView != null && bubbleTextView.getName() != null) {
                this.f16874t.f16892W0.getName().setAlpha(1.0f);
            }
            if (this.f16874t.getVisibility() != 0) {
                this.f16874t.setVisibility(0);
            }
            if (!Launcher.isUseLiquidGlass && !w3.M.K()) {
                this.f16874t.invalidate();
                return;
            }
            this.f16874t.setMotionLodEnabled(false);
            this.f16874t.q();
            this.f16874t.q0(0.0f);
        }
    }

    public final void c0(String str) {
        AccessibilityManager accessibilityManager = (AccessibilityManager) getContext().getSystemService("accessibility");
        if (accessibilityManager.isEnabled()) {
            AccessibilityEvent obtain = AccessibilityEvent.obtain(32);
            onInitializeAccessibilityEvent(obtain);
            obtain.getText().add(str);
            accessibilityManager.sendAccessibilityEvent(obtain);
        }
    }

    public final void d0(int i6, C1636p0 c1636p0) {
        boolean z5;
        float f6;
        if (this.f16861h0 != i6) {
            FolderPagedView folderPagedView = this.f16875u;
            folderPagedView.getClass();
            if (i6 == 0) {
                z5 = true;
            } else {
                z5 = false;
            }
            if (z5 ^ folderPagedView.f16919y0) {
                f6 = -0.07f;
            } else {
                f6 = 0.07f;
            }
            int O5 = (folderPagedView.O(folderPagedView.getNextPage()) + ((int) (f6 * folderPagedView.getWidth()))) - folderPagedView.getScrollX();
            if (O5 != 0) {
                folderPagedView.f17261x.f19615p = new DecelerateInterpolator();
                folderPagedView.f17261x.a(folderPagedView.getScrollX(), O5, 500);
                folderPagedView.invalidate();
            }
            this.f16861h0 = i6;
        }
        RunnableC1550a runnableC1550a = this.f16867m;
        if (runnableC1550a.f17547o && this.f16862i0 == i6) {
            return;
        }
        this.f16862i0 = i6;
        runnableC1550a.a();
        runnableC1550a.f17546n = new I0(this, c1636p0, 1);
        runnableC1550a.b(500L);
        this.f16864k.a();
        this.f16841J = this.f16843L;
    }

    @Override // android.view.View
    public final boolean dispatchPopulateAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
        return true;
    }

    @Override // android.view.View
    public final void draw(Canvas canvas) {
        if (this.f16834C) {
            return;
        }
        super.draw(canvas);
    }

    @Override // com.luutinhit.launcher6.InterfaceC1640q0
    public final boolean e() {
        return true;
    }

    public final void e0() {
        ArrayList<View> itemsInReadingOrder = getItemsInReadingOrder();
        ArrayList arrayList = new ArrayList();
        for (int i6 = 0; i6 < itemsInReadingOrder.size(); i6++) {
            AbstractC1584i1 abstractC1584i1 = (AbstractC1584i1) itemsInReadingOrder.get(i6).getTag();
            abstractC1584i1.f18367u = i6;
            arrayList.add(abstractC1584i1);
        }
        long j6 = this.f16873s.f18357k;
        HandlerThread handlerThread = LauncherModel.f17119A;
        Launcher launcher = this.f16871q;
        Objects.toString(launcher);
        Objects.toString(arrayList);
        ArrayList arrayList2 = new ArrayList();
        int size = arrayList.size();
        for (int i7 = 0; i7 < size; i7++) {
            AbstractC1584i1 abstractC1584i12 = (AbstractC1584i1) arrayList.get(i7);
            abstractC1584i12.f18359m = j6;
            abstractC1584i12.f18360n = 0;
            ContentValues contentValues = new ContentValues();
            contentValues.put("container", Long.valueOf(abstractC1584i12.f18359m));
            contentValues.put("cellX", Integer.valueOf(abstractC1584i12.f18361o));
            contentValues.put("cellY", Integer.valueOf(abstractC1584i12.f18362p));
            contentValues.put("rank", Integer.valueOf(abstractC1584i12.f18367u));
            contentValues.put("screen", Long.valueOf(abstractC1584i12.f18360n));
            arrayList2.add(contentValues);
        }
        Objects.toString(launcher);
        Objects.toString(arrayList2);
        Objects.toString(arrayList);
        LauncherModel.A(new F1.c(arrayList, arrayList2, new Throwable().getStackTrace(), launcher.getContentResolver(), 13));
    }

    @Override // com.luutinhit.launcher6.InterfaceC1640q0
    public final void f(Rect rect) {
        getHitRect(rect);
        int i6 = rect.left;
        int i7 = this.f16860g0;
        rect.left = i6 - i7;
        rect.right += i7;
    }

    public final void f0() {
        View firstItem = this.f16875u.getFirstItem();
        View lastItem = this.f16875u.getLastItem();
        if (firstItem != null && lastItem != null) {
            this.f16840I.setNextFocusDownId(lastItem.getId());
            this.f16840I.setNextFocusRightId(lastItem.getId());
            this.f16840I.setNextFocusLeftId(lastItem.getId());
            this.f16840I.setNextFocusUpId(lastItem.getId());
            this.f16840I.setNextFocusForwardId(firstItem.getId());
            setNextFocusDownId(firstItem.getId());
            setNextFocusRightId(firstItem.getId());
            setNextFocusLeftId(firstItem.getId());
            setNextFocusUpId(firstItem.getId());
            setOnKeyListener(new F0(this, lastItem));
        }
    }

    public ViewGroup getContent() {
        return this.f16875u;
    }

    public View getEditTextRegion() {
        return this.f16840I;
    }

    public P0 getInfo() {
        return this.f16873s;
    }

    @Override // com.luutinhit.launcher6.InterfaceC1624m0
    public float getIntrinsicIconScaleFactor() {
        return 1.0f;
    }

    public int getItemCount() {
        return this.f16875u.getItemCount();
    }

    public ArrayList<View> getItemsInReadingOrder() {
        boolean z5 = this.f16846O;
        ArrayList<View> arrayList = this.f16869o;
        if (z5) {
            arrayList.clear();
            FolderPagedView folderPagedView = this.f16875u;
            for (int i6 = 0; i6 < folderPagedView.getChildCount(); i6++) {
                CellLayout cellLayout = (CellLayout) folderPagedView.getChildAt(i6);
                for (int i7 = 0; i7 < cellLayout.getCountY(); i7++) {
                    for (int i8 = 0; i8 < cellLayout.getCountX(); i8++) {
                        View e = cellLayout.f16637M.e(i8, i7);
                        if (e != null) {
                            arrayList.add(e);
                        }
                    }
                }
            }
            this.f16846O = false;
        }
        return arrayList;
    }

    @Override // com.luutinhit.launcher6.InterfaceC1640q0
    public final void h() {
        RunnableC1550a runnableC1550a = this.f16864k;
        if (runnableC1550a.f17547o) {
            runnableC1550a.a();
            this.f16863j0.j(runnableC1550a);
        }
    }

    @Override // com.luutinhit.launcher6.b3
    public final void j() {
        this.f16859e0 = true;
    }

    /* JADX WARN: Removed duplicated region for block: B:108:0x0196  */
    /* JADX WARN: Removed duplicated region for block: B:133:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:145:0x0212  */
    /* JADX WARN: Removed duplicated region for block: B:153:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0094  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x00d8  */
    @Override // android.view.ViewGroup, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void onAttachedToWindow() {
        DragLayer dragLayer;
        int i6;
        int i7;
        Bitmap Z5;
        Bitmap bitmap;
        int i8;
        int i9;
        boolean z5;
        LiquidGlassView liquidGlassView;
        int i10;
        LiquidGlassView liquidGlassView2;
        int i11;
        int i12;
        char c6;
        View[] viewArr;
        A0 a02;
        Launcher launcher;
        Bitmap bitmap2;
        int i13;
        int i14;
        super.onAttachedToWindow();
        Launcher launcher2 = this.f16871q;
        View view = null;
        if (launcher2 != null) {
            dragLayer = launcher2.getDragLayer();
        } else {
            dragLayer = null;
        }
        if (dragLayer != null) {
            i6 = dragLayer.getWidth();
        } else {
            i6 = 0;
        }
        if (dragLayer != null) {
            i7 = dragLayer.getHeight();
        } else {
            i7 = 0;
        }
        Launcher launcher3 = this.f16871q;
        if (launcher3 != null && launcher3.getBlurWallpaperProvider() != null) {
            Z5 = this.f16871q.getBlurWallpaperProvider().g;
        } else {
            Z5 = Z();
        }
        Bitmap bitmap3 = Z5;
        Bitmap Z6 = Z();
        Bitmap bitmap4 = this.f16880z;
        if (bitmap4 != null && !bitmap4.isRecycled()) {
            bitmap = this.f16880z;
        } else {
            bitmap = null;
        }
        int i15 = this.f16832A;
        if (i15 > 0) {
            i8 = i15;
        } else {
            i8 = i6;
        }
        int i16 = this.f16833B;
        if (i16 > 0) {
            i9 = i16;
        } else {
            i9 = i7;
        }
        this.f16880z = null;
        this.f16832A = 0;
        this.f16833B = 0;
        boolean f6 = w3.P.f();
        int i17 = Build.VERSION.SDK_INT;
        if (i17 < 33 && f6 && w3.M.K()) {
            SparseArray sparseArray = BubbleTextView.f16569x1;
            if (AbstractC2180b.q()) {
                z5 = true;
                if (w3.M.K() && (launcher = this.f16871q) != null) {
                    if (!z5) {
                        if (this.f16878x == null) {
                            this.f16878x = new C1957e(true);
                        }
                        if (bitmap != null) {
                            bitmap2 = bitmap;
                        } else if (bitmap3 != null && !bitmap3.isRecycled()) {
                            bitmap2 = bitmap3;
                        } else {
                            bitmap2 = Z6;
                        }
                        if (bitmap != null) {
                            i13 = i8;
                        } else {
                            i13 = i6;
                        }
                        if (bitmap != null) {
                            i14 = i9;
                        } else {
                            i14 = i7;
                        }
                        if (bitmap2 != null && !bitmap2.isRecycled()) {
                            this.f16878x.f(bitmap2, 0, 0, i13, i14);
                        }
                        H(this.f16878x);
                    } else if (launcher.getLiquidGlassBackdropManager() != null) {
                        H(this.f16871q.getLiquidGlassBackdropManager());
                    }
                }
                if (i17 >= 31 && dragLayer != null) {
                    if (i17 < 33 && f6) {
                        a02 = this.f16839H;
                    } else {
                        a02 = null;
                    }
                    dragLayer.setFolderBackdropCapture(this, this.f16874t, true, a02);
                }
                if (!Launcher.isUseLiquidGlass && (liquidGlassView2 = this.f16876v) != null) {
                    liquidGlassView2.setGlassEnabled(true);
                    this.f16876v.setBackground(null);
                    H0 h02 = this.f16836E;
                    if (dragLayer != null) {
                        dragLayer.getLocationOnScreen(h02.f16987f);
                    } else {
                        h02.getClass();
                    }
                    if (!f6) {
                        if (bitmap != null && !bitmap.isRecycled()) {
                            bitmap.recycle();
                        }
                        this.f16876v.setLiveBackdropSource(null);
                        C1963k c1963k = this.f16879y;
                        if (c1963k != null) {
                            c1963k.a();
                            this.f16879y = null;
                        }
                        Launcher launcher4 = this.f16871q;
                        if (launcher4 != null && launcher4.getLiquidGlassBackdropManager() != null) {
                            this.f16876v.setBackdropManager(this.f16871q.getLiquidGlassBackdropManager());
                            return;
                        } else {
                            if (bitmap3 != null && !bitmap3.isRecycled()) {
                                this.f16876v.R(bitmap3, 0, 0, false, i6, i7);
                                return;
                            }
                            return;
                        }
                    }
                    this.f16876v.setBackdropManager(null);
                    if (bitmap != null) {
                        this.f16876v.R(bitmap, 0, 0, true, i8, i9);
                    } else if (bitmap3 != null && !bitmap3.isRecycled()) {
                        i11 = i17;
                        i12 = 33;
                        c6 = 0;
                        this.f16876v.R(bitmap3, 0, 0, false, i6, i7);
                        if (i11 < i12 && dragLayer != null) {
                            this.f16876v.setLiveBackdropSource(this.f16838G);
                            return;
                        }
                        if (dragLayer == null) {
                            C1963k c1963k2 = this.f16879y;
                            if (c1963k2 != null) {
                                c1963k2.a();
                                this.f16879y = null;
                            }
                            if (!this.f16835D && bitmap == null) {
                                Launcher launcher5 = this.f16871q;
                                if (launcher5 != null) {
                                    view = launcher5.findViewById(R.id.blur_background);
                                }
                                FolderIcon folderIcon = this.f16874t;
                                if (folderIcon != null && view != null) {
                                    viewArr = new View[3];
                                    viewArr[c6] = this;
                                    viewArr[1] = folderIcon;
                                    viewArr[2] = view;
                                } else if (folderIcon != null) {
                                    viewArr = new View[2];
                                    viewArr[c6] = this;
                                    viewArr[1] = folderIcon;
                                } else if (view != null) {
                                    viewArr = new View[2];
                                    viewArr[c6] = this;
                                    viewArr[1] = view;
                                } else {
                                    viewArr = new View[1];
                                    viewArr[c6] = this;
                                }
                                C1963k c1963k3 = new C1963k(this.f16876v, dragLayer, Z6, viewArr);
                                this.f16879y = c1963k3;
                                c1963k3.f22867D = true;
                                c1963k3.f22868E = Math.max(0, Math.min(25, 5));
                                if (z5) {
                                    this.f16879y.f22871H = new A0(this);
                                }
                                this.f16879y.c();
                                return;
                            }
                            return;
                        }
                        return;
                    }
                    i11 = i17;
                    i12 = 33;
                    c6 = 0;
                    if (i11 < i12) {
                    }
                    if (dragLayer == null) {
                    }
                } else {
                    if (bitmap != null && !bitmap.isRecycled()) {
                        bitmap.recycle();
                    }
                    X();
                    liquidGlassView = this.f16876v;
                    if (liquidGlassView == null) {
                        liquidGlassView.setLiveBackdropSource(null);
                        this.f16876v.setGlassEnabled(false);
                        LiquidGlassView liquidGlassView3 = this.f16876v;
                        Launcher launcher6 = this.f16871q;
                        if (launcher6 != null && launcher6.isDarkMode) {
                            i10 = R.drawable.folder_background_dark;
                        } else {
                            i10 = R.drawable.folder_background;
                        }
                        liquidGlassView3.setBackgroundResource(i10);
                        return;
                    }
                    return;
                }
            }
        }
        z5 = false;
        if (w3.M.K()) {
            if (!z5) {
            }
        }
        if (i17 >= 31) {
            if (i17 < 33) {
            }
            a02 = null;
            dragLayer.setFolderBackdropCapture(this, this.f16874t, true, a02);
        }
        if (!Launcher.isUseLiquidGlass) {
        }
        if (bitmap != null) {
            bitmap.recycle();
        }
        X();
        liquidGlassView = this.f16876v;
        if (liquidGlassView == null) {
        }
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        if (view.getTag() instanceof W2) {
            this.f16871q.onClick(view);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        H0 h02 = this.f16836E;
        h02.k();
        h02.d();
        h02.e();
        h02.i();
        h02.q(false);
        h02.p(false);
        h02.n();
        h02.m(true);
        h02.j(true);
        h02.f16976Y = false;
        h02.f16975X = -1.0f;
        N();
        b0();
        super.onDetachedFromWindow();
    }

    @Override // android.widget.TextView.OnEditorActionListener
    public final boolean onEditorAction(TextView textView, int i6, KeyEvent keyEvent) {
        if (i6 == 6) {
            O();
            return true;
        }
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v5, types: [java.lang.Object, android.view.ActionMode$Callback] */
    @Override // android.view.View
    public final void onFinishInflate() {
        super.onFinishInflate();
        LiquidGlassView liquidGlassView = (LiquidGlassView) findViewById(R.id.folder_content_wrapper);
        this.f16876v = liquidGlassView;
        if (liquidGlassView != null) {
            liquidGlassView.setSnowflakesEnabled(false);
        }
        this.f16875u = (FolderPagedView) findViewById(R.id.folder_content);
        this.f16877w = findViewById(R.id.folder_page_indicator);
        this.f16875u.setFolder(this);
        C1555b0 deviceProfile = this.f16871q.getDeviceProfile();
        FolderPagedView folderPagedView = this.f16875u;
        int i6 = deviceProfile.f17774E;
        folderPagedView.setPadding(i6, deviceProfile.f17785P, i6, i6 * 2);
        ExtendedEditText extendedEditText = (ExtendedEditText) findViewById(R.id.folder_name);
        this.f16840I = extendedEditText;
        extendedEditText.setOnBackKeyListener(new C0(this, 1));
        this.f16840I.setOnFocusChangeListener(this);
        if (!f3.f18255h) {
            this.f16840I.setCustomSelectionActionModeCallback(new Object());
        }
        this.f16840I.setOnEditorActionListener(this);
        this.f16840I.setSelectAllOnFocus(true);
        ExtendedEditText extendedEditText2 = this.f16840I;
        extendedEditText2.setInputType(extendedEditText2.getInputType() | 532480);
    }

    @Override // android.view.View.OnFocusChangeListener
    public final void onFocusChange(View view, boolean z5) {
        ExtendedEditText extendedEditText = this.f16840I;
        if (view == extendedEditText) {
            if (z5) {
                extendedEditText.setHint("");
                this.f16855a0 = true;
            } else {
                O();
            }
        }
    }

    @Override // android.widget.LinearLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z5, int i6, int i7, int i8, int i9) {
        LiquidGlassView liquidGlassView;
        super.onLayout(z5, i6, i7, i8, i9);
        H0 h02 = this.f16836E;
        if (h02.f16953I == null && h02.f16955J == null) {
            Folder folder = h02.f16966O0;
            if (folder.f16844M == 1 && (liquidGlassView = folder.f16876v) != null && liquidGlassView.getWidth() > 0 && folder.f16876v.getHeight() > 0) {
                ViewParent parent = folder.getParent();
                if (parent instanceof DragLayer) {
                    DragLayer dragLayer = (DragLayer) parent;
                    if (dragLayer != null) {
                        dragLayer.getLocationOnScreen(h02.f16987f);
                    }
                    h02.g(dragLayer);
                    h02.h();
                    h02.a(h02.f16973V);
                }
            }
        }
    }

    @Override // android.view.View.OnLongClickListener
    public final boolean onLongClick(View view) {
        Launcher launcher = this.f16871q;
        if (!launcher.isShaking() && !launcher.showingFloatingMenu && (view instanceof BubbleTextView)) {
            launcher.vibrate();
            launcher.openFloatingMenu(view);
            return true;
        }
        launcher.closeFloatingMenu();
        if (!launcher.isShaking()) {
            launcher.onShakingAllApps();
            return true;
        }
        view.clearAnimation();
        if (!launcher.isDraggingEnabled() || G(view, false)) {
            return true;
        }
        return false;
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        return true;
    }

    @Override // g3.InterfaceC1770c
    public final void q(boolean z5) {
        for (int i6 = 0; i6 < this.f16875u.getChildCount(); i6++) {
            ((CellLayout) this.f16875u.getChildAt(i6)).n(1, z5);
        }
        this.f16871q.getWorkspace().setAddNewPageOnDrag(!z5);
    }

    @Override // com.luutinhit.launcher6.InterfaceC1624m0
    public final boolean r() {
        return false;
    }

    @Override // com.luutinhit.launcher6.InterfaceC1640q0
    public final void s(C1636p0 c1636p0) {
        B0 b02;
        View view;
        InterfaceC1624m0 interfaceC1624m0 = c1636p0.f19059h;
        Launcher launcher = this.f16871q;
        if (interfaceC1624m0 != launcher.getWorkspace() && !(c1636p0.f19059h instanceof Folder)) {
            b02 = new B0(this, 0);
        } else {
            b02 = null;
        }
        FolderPagedView folderPagedView = this.f16875u;
        if (this.f16843L / folderPagedView.f16911E0 != folderPagedView.getNextPage()) {
            this.f16841J = R(c1636p0, null);
            this.f16863j0.j(this.f16864k);
            this.f16867m.a();
            this.f16868n.a();
        }
        this.f16875u.z0();
        W2 w22 = this.f16847P;
        if (this.f16849R) {
            FolderPagedView folderPagedView2 = this.f16875u;
            int i6 = this.f16843L;
            view = folderPagedView2.A0(w22);
            folderPagedView2.w0(view, w22, i6);
            LauncherModel.d(this.f16871q, w22, this.f16873s.f18357k, 0L, w22.f18361o, w22.f18362p);
            if (c1636p0.f19059h != this) {
                e0();
            }
            this.f16849R = false;
        } else {
            view = this.f16848Q;
            this.f16875u.w0(view, w22, this.f16843L);
        }
        if (c1636p0.f19058f.f19039r) {
            float scaleX = getScaleX();
            float scaleY = getScaleY();
            setScaleX(1.0f);
            setScaleY(1.0f);
            launcher.getDragLayer().animateViewIntoPosition(c1636p0.f19058f, view, b02, null);
            setScaleX(scaleX);
            setScaleY(scaleY);
        } else {
            c1636p0.f19063l = false;
            view.setVisibility(0);
        }
        this.f16846O = true;
        V();
        this.f16850S = true;
        this.f16873s.f(w22);
        this.f16850S = false;
        this.f16847P = null;
        this.f16851T = false;
        if (this.f16875u.getPageCount() > 1) {
            this.f16873s.h(4, launcher, true);
        }
    }

    public void setDragController(C1563d0 c1563d0) {
        this.f16872r = c1563d0;
    }

    public void setFolderBackgroundBitmap(Bitmap bitmap) {
        int i6;
        int i7;
        if (this.f16876v != null && bitmap != null && !bitmap.isRecycled()) {
            Launcher launcher = this.f16871q;
            if (launcher != null && launcher.getBlurWallpaperProvider() != null) {
                i6 = launcher.getBlurWallpaperProvider().m();
            } else {
                i6 = 0;
            }
            if (launcher != null && launcher.getBlurWallpaperProvider() != null) {
                i7 = launcher.getBlurWallpaperProvider().l();
            } else {
                i7 = 0;
            }
            this.f16876v.R(bitmap, 0, 0, false, i6, i7);
        }
    }

    public void setFolderBackgroundResource(int i6) {
        if (!Launcher.isUseLiquidGlass) {
            this.f16876v.setBackgroundResource(i6);
        }
    }

    public void setFolderIcon(FolderIcon folderIcon) {
        this.f16874t = folderIcon;
    }

    @Override // m3.InterfaceC1961i
    public void setSuppressDrawForCapture(boolean z5) {
        this.f16834C = z5;
    }

    public void setUsingSharedBlurCapture(boolean z5) {
        this.f16835D = z5;
    }

    @Override // com.luutinhit.launcher6.InterfaceC1624m0
    public final boolean t() {
        return true;
    }

    @Override // com.luutinhit.launcher6.InterfaceC1640q0
    public final boolean u(C1636p0 c1636p0) {
        int i6 = ((AbstractC1584i1) c1636p0.g).f18358l;
        if (i6 != 0 && i6 != 1) {
            return false;
        }
        this.f16875u.getClass();
        return true;
    }

    @Override // com.luutinhit.launcher6.O0
    public final void v() {
        f0();
    }

    @Override // com.luutinhit.launcher6.b3
    public final void w(boolean z5) {
        this.f16859e0 = false;
        this.f0 = z5;
        E0 e02 = this.f16858d0;
        if (e02 != null) {
            e02.run();
        }
    }

    @Override // g3.InterfaceC1770c
    public final void x(J j6, boolean z5) {
        G(j6.f17064a, true);
    }

    @Override // com.luutinhit.launcher6.O0
    public final void y(W2 w22) {
        if (this.f16850S) {
            return;
        }
        FolderPagedView folderPagedView = this.f16875u;
        folderPagedView.w0(folderPagedView.A0(w22), w22, folderPagedView.x0());
        this.f16846O = true;
        LauncherModel.d(this.f16871q, w22, this.f16873s.f18357k, 0L, w22.f18361o, w22.f18362p);
    }

    @Override // com.luutinhit.launcher6.InterfaceC1640q0
    public final void z(C1636p0 c1636p0) {
        T(c1636p0);
    }

    @Override // com.luutinhit.launcher6.O0
    public final void a(String str) {
    }

    @Override // com.luutinhit.launcher6.InterfaceC1559c0
    public final void E(InterfaceC1624m0 interfaceC1624m0, Object obj) {
    }
}
