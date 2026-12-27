package com.luutinhit.launcher6.widget;

import A3.f;
import B3.b;
import B3.g;
import B3.h;
import B3.i;
import B3.k;
import B3.n;
import B3.p;
import B3.q;
import B3.s;
import B3.x;
import D3.y;
import android.appwidget.AppWidgetProviderInfo;
import android.content.Context;
import android.content.pm.ActivityInfo;
import android.content.res.TypedArray;
import android.graphics.Bitmap;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.text.SpannableString;
import android.text.style.TtsSpan;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.view.inputmethod.InputMethodManager;
import android.widget.Toast;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.bumptech.glide.c;
import com.google.android.renderscript.R;
import com.luutinhit.launcher6.AbstractC1584i1;
import com.luutinhit.launcher6.BubbleTextView;
import com.luutinhit.launcher6.C1561c2;
import com.luutinhit.launcher6.C1563d0;
import com.luutinhit.launcher6.C1636p0;
import com.luutinhit.launcher6.CellLayout;
import com.luutinhit.launcher6.DeleteDropTarget;
import com.luutinhit.launcher6.ExtendedEditText;
import com.luutinhit.launcher6.Folder;
import com.luutinhit.launcher6.InterfaceC1564d1;
import com.luutinhit.launcher6.InterfaceC1624m0;
import com.luutinhit.launcher6.Launcher;
import com.luutinhit.launcher6.Q2;
import com.luutinhit.launcher6.RunnableC1668x1;
import com.luutinhit.launcher6.T1;
import com.luutinhit.launcher6.Workspace;
import com.luutinhit.launcher6.X0;
import com.luutinhit.launcher6.editscreen.LinearLayoutRound;
import com.luutinhit.launcher6.f3;
import com.luutinhit.launcher6.l3;
import com.luutinhit.launcher6.leftpage.widgets.AppSuggestionsWidget;
import com.luutinhit.launcher6.leftpage.widgets.ClockWidget_2x2;
import com.luutinhit.launcher6.util.SpeedLinearLayoutManager;
import com.luutinhit.launcher6.widget.WidgetsContainerView;
import com.luutinhit.launcher6.widget.view.SlidingUpWidgetsCellAppStyle;
import java.util.Objects;
import java.util.concurrent.atomic.AtomicReference;
import r0.AbstractC2049D;
import s3.C2119h;
import w3.C2194p;
import w3.M;
import w3.N;

/* loaded from: classes.dex */
public class WidgetsContainerView extends f implements View.OnLongClickListener, View.OnClickListener, InterfaceC1624m0, InterfaceC1564d1 {

    /* renamed from: u0, reason: collision with root package name */
    public static final /* synthetic */ int f19404u0 = 0;

    /* renamed from: V, reason: collision with root package name */
    public final Launcher f19405V;

    /* renamed from: W, reason: collision with root package name */
    public final C1563d0 f19406W;

    /* renamed from: a0, reason: collision with root package name */
    public final X0 f19407a0;

    /* renamed from: b0, reason: collision with root package name */
    public final Rect f19408b0;

    /* renamed from: c0, reason: collision with root package name */
    public RecyclerView f19409c0;

    /* renamed from: d0, reason: collision with root package name */
    public final x f19410d0;

    /* renamed from: e0, reason: collision with root package name */
    public SpeedLinearLayoutManager f19411e0;
    public AppCompatImageView f0;

    /* renamed from: g0, reason: collision with root package name */
    public ExtendedEditText f19412g0;

    /* renamed from: h0, reason: collision with root package name */
    public C2119h f19413h0;

    /* renamed from: i0, reason: collision with root package name */
    public Toast f19414i0;

    /* renamed from: j0, reason: collision with root package name */
    public l3 f19415j0;

    /* renamed from: k0, reason: collision with root package name */
    public final InputMethodManager f19416k0;

    /* renamed from: l0, reason: collision with root package name */
    public boolean f19417l0;

    /* renamed from: m0, reason: collision with root package name */
    public LinearLayoutRound f19418m0;

    /* renamed from: n0, reason: collision with root package name */
    public View f19419n0;

    /* renamed from: o0, reason: collision with root package name */
    public boolean f19420o0;

    /* renamed from: p0, reason: collision with root package name */
    public boolean f19421p0;

    /* renamed from: q0, reason: collision with root package name */
    public AtomicReference f19422q0;

    /* renamed from: r0, reason: collision with root package name */
    public boolean f19423r0;

    /* renamed from: s0, reason: collision with root package name */
    public final s f19424s0;

    /* renamed from: t0, reason: collision with root package name */
    public int f19425t0;

    public WidgetsContainerView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f19408b0 = new Rect();
        this.f19420o0 = false;
        this.f19421p0 = false;
        this.f19423r0 = false;
        this.f19424s0 = new s(0, this);
        this.f19425t0 = M.f24670x;
        Launcher launcher = (Launcher) context;
        this.f19405V = launcher;
        this.f19406W = launcher.getDragController();
        this.f19410d0 = new x(context, this, this, this, launcher);
        this.f19407a0 = T1.b().f17366b;
        this.f19416k0 = (InputMethodManager) context.getSystemService("input_method");
        this.f19417l0 = launcher.isDarkMode;
    }

    private l3 getWidgetPreviewLoader() {
        if (this.f19415j0 == null) {
            this.f19415j0 = T1.b().f17367c;
        }
        return this.f19415j0;
    }

    public static void z(View view) {
        if (view != null) {
            if (view instanceof BubbleTextView) {
                ((BubbleTextView) view).q0();
                return;
            }
            if (view instanceof AppSuggestionsWidget) {
                ((AppSuggestionsWidget) view).U0();
                return;
            }
            if (view instanceof ClockWidget_2x2) {
                C2194p c2194p = ((ClockWidget_2x2) view).f18595q;
                if (c2194p != null && c2194p.a()) {
                    c2194p.invalidateSelf();
                    return;
                }
                return;
            }
            if (view instanceof ViewGroup) {
                ViewGroup viewGroup = (ViewGroup) view;
                int childCount = viewGroup.getChildCount();
                for (int i6 = 0; i6 < childCount; i6++) {
                    z(viewGroup.getChildAt(i6));
                }
            }
        }
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [h4.b, java.util.concurrent.atomic.AtomicReference] */
    /* JADX WARN: Type inference failed for: r0v10, types: [h4.b, java.util.concurrent.atomic.AtomicReference] */
    public final void A() {
        ?? r02 = this.f19422q0;
        if (r02 != 0 && !r02.e()) {
            this.f19422q0.b();
        }
        this.f19422q0 = null;
        Toast toast = this.f19414i0;
        if (toast != null) {
            toast.cancel();
            this.f19414i0 = null;
        }
        ExtendedEditText extendedEditText = this.f19412g0;
        if (extendedEditText != null && extendedEditText.length() > 0) {
            this.f19421p0 = true;
            try {
                this.f19412g0.setText("");
            } finally {
                this.f19421p0 = false;
            }
        }
        AppCompatImageView appCompatImageView = this.f0;
        if (appCompatImageView != null) {
            appCompatImageView.setVisibility(8);
        }
        RecyclerView recyclerView = this.f19409c0;
        if (recyclerView != null) {
            if (recyclerView.getAdapter() != null) {
                this.f19409c0.setAdapter(null);
            }
            this.f19409c0.getRecycledViewPool().a();
        }
        C2119h c2119h = this.f19413h0;
        if (c2119h != null) {
            synchronized (c2119h) {
                c2119h.f24065b.clear();
                c2119h.f24067d.clear();
            }
            this.f19410d0.f642p = null;
        }
        View view = this.f19419n0;
        if (view != null) {
            this.f19420o0 = false;
            view.setVisibility(8);
        }
        l3 l3Var = this.f19415j0;
        if (l3Var != null) {
            l3Var.f18445j.post(new RunnableC1668x1(8, l3Var));
        }
        try {
            c.b(getContext().getApplicationContext()).e(20);
        } catch (Throwable unused) {
        }
    }

    public final void B() {
        Toast toast = this.f19414i0;
        if (toast != null) {
            toast.cancel();
        }
        CharSequence text = getContext().getText(R.string.long_press_widget_to_add);
        String string = getContext().getString(R.string.long_accessible_way_to_add);
        if (f3.f18258k) {
            SpannableString spannableString = new SpannableString(text);
            spannableString.setSpan(new TtsSpan.TextBuilder(string).build(), 0, spannableString.length(), 18);
            text = spannableString;
        }
        Toast makeText = Toast.makeText(getContext(), text, 0);
        this.f19414i0 = makeText;
        makeText.show();
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x0042  */
    @Override // com.luutinhit.launcher6.InterfaceC1624m0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void F(View view, C1636p0 c1636p0, boolean z5) {
        boolean z6;
        Launcher launcher = this.f19405V;
        if (!z5 || (view != launcher.getWorkspace() && !(view instanceof DeleteDropTarget) && !(view instanceof Folder))) {
            launcher.exitSpringLoadedDragModeDelayed(true, Launcher.EXIT_SPRINGLOADED_MODE_SHORT_TIMEOUT, null);
        }
        launcher.unlockScreenOrientation(false);
        if (!z5) {
            if (view instanceof Workspace) {
                CellLayout cellLayout = (CellLayout) ((Workspace) view).getChildAt(launcher.getCurrentWorkspaceScreen());
                AbstractC1584i1 abstractC1584i1 = (AbstractC1584i1) c1636p0.g;
                if (cellLayout != null) {
                    z6 = !cellLayout.p(abstractC1584i1.f18363q, abstractC1584i1.f18364r, null);
                    if (z6) {
                        launcher.showOutOfSpaceMessage(false);
                    }
                    c1636p0.f19063l = false;
                }
            }
            z6 = false;
            if (z6) {
            }
            c1636p0.f19063l = false;
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void clearFocus() {
        x xVar = this.f19410d0;
        InputMethodManager inputMethodManager = this.f19416k0;
        if (inputMethodManager != null) {
            inputMethodManager.hideSoftInputFromWindow(getWindowToken(), 0);
        }
        super.clearFocus();
        try {
            ExtendedEditText extendedEditText = this.f19412g0;
            if (extendedEditText != null && extendedEditText.length() > 0) {
                this.f19421p0 = true;
                try {
                    this.f19412g0.setText("");
                    this.f19421p0 = false;
                } catch (Throwable th) {
                    this.f19421p0 = false;
                    throw th;
                }
            }
            C2119h c2119h = this.f19413h0;
            if (c2119h != null) {
                c2119h.a();
                xVar.f642p = this.f19413h0;
                RecyclerView recyclerView = this.f19409c0;
                if (recyclerView != null && recyclerView.getAdapter() == xVar && !this.f19409c0.X()) {
                    xVar.f();
                }
            }
        } catch (Throwable th2) {
            th2.getMessage();
        }
    }

    @Override // com.luutinhit.launcher6.InterfaceC1624m0
    public float getIntrinsicIconScaleFactor() {
        return 0.0f;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        Launcher launcher = this.f19405V;
        if (launcher.isWidgetsViewVisible()) {
            launcher.getWorkspace().getClass();
            boolean z5 = view instanceof y;
            B();
        }
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [h4.b, java.util.concurrent.atomic.AtomicReference] */
    /* JADX WARN: Type inference failed for: r0v3, types: [h4.b, java.util.concurrent.atomic.AtomicReference] */
    @Override // A3.f, android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        ?? r02 = this.f19422q0;
        if (r02 != 0 && !r02.e()) {
            this.f19422q0.b();
        }
        this.f19422q0 = null;
        super.onDetachedFromWindow();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v19, types: [java.lang.Object, w3.N, r0.J] */
    /* JADX WARN: Type inference failed for: r0v6, types: [r0.L, androidx.recyclerview.widget.LinearLayoutManager, com.luutinhit.launcher6.util.SpeedLinearLayoutManager] */
    @Override // A3.f, android.view.View
    public final void onFinishInflate() {
        int i6;
        super.onFinishInflate();
        LinearLayoutRound linearLayoutRound = (LinearLayoutRound) findViewById(R.id.widgets_view_content);
        this.f19418m0 = linearLayoutRound;
        if (this.f19417l0) {
            i6 = -14935012;
        } else {
            i6 = -2565928;
        }
        linearLayoutRound.setDarkModeBackgroundColor(i6);
        this.f19409c0 = (RecyclerView) findViewById(R.id.widgets_list_view);
        Launcher launcher = this.f19405V;
        ?? linearLayoutManager = new LinearLayoutManager(1);
        this.f19411e0 = linearLayoutManager;
        this.f19409c0.setLayoutManager(linearLayoutManager);
        RecyclerView recyclerView = this.f19409c0;
        x xVar = this.f19410d0;
        recyclerView.setAdapter(xVar);
        xVar.f645s = this.f19417l0;
        this.f0 = (AppCompatImageView) findViewById(R.id.action_clear);
        this.f19412g0 = (ExtendedEditText) findViewById(R.id.search_widget);
        this.f19419n0 = findViewById(R.id.divider_line_widget);
        this.f19412g0.addTextChangedListener(this.f19424s0);
        this.f19409c0.m(new p(0, this));
        ?? obj = new Object();
        TypedArray obtainStyledAttributes = launcher.obtainStyledAttributes(N.f24673l);
        obj.f24674k = launcher.getDrawable(R.drawable.divider_white);
        obtainStyledAttributes.recycle();
        this.f19409c0.l(obj);
        final int i7 = 0;
        this.f0.setOnClickListener(new View.OnClickListener(this) { // from class: B3.j

            /* renamed from: l, reason: collision with root package name */
            public final /* synthetic */ WidgetsContainerView f571l;

            {
                this.f571l = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                WidgetsContainerView widgetsContainerView = this.f571l;
                switch (i7) {
                    case 0:
                        if (widgetsContainerView.f19412g0.length() > 0) {
                            widgetsContainerView.f19412g0.setText("");
                            return;
                        }
                        return;
                    default:
                        int i8 = WidgetsContainerView.f19404u0;
                        widgetsContainerView.setPanelState(A3.e.f100l);
                        return;
                }
            }
        });
        final int i8 = 1;
        findViewById(R.id.out_side_widgets_view).setOnClickListener(new View.OnClickListener(this) { // from class: B3.j

            /* renamed from: l, reason: collision with root package name */
            public final /* synthetic */ WidgetsContainerView f571l;

            {
                this.f571l = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                WidgetsContainerView widgetsContainerView = this.f571l;
                switch (i8) {
                    case 0:
                        if (widgetsContainerView.f19412g0.length() > 0) {
                            widgetsContainerView.f19412g0.setText("");
                            return;
                        }
                        return;
                    default:
                        int i82 = WidgetsContainerView.f19404u0;
                        widgetsContainerView.setPanelState(A3.e.f100l);
                        return;
                }
            }
        });
        a(new q(this, 0));
        this.f19409c0.setOnTouchListener(new k(this, 0));
    }

    /* JADX WARN: Removed duplicated region for block: B:31:0x020d  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x01df  */
    @Override // android.view.View.OnLongClickListener
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean onLongClick(View view) {
        ActivityInfo activityInfo;
        Drawable s4;
        Bitmap i6;
        float f6;
        int width;
        float f7;
        Bitmap i7;
        float f8;
        int width2;
        boolean z5 = true;
        int i8 = 0;
        String.format("onLonglick [v=%s]", view);
        if (view != null && view.getTag() != null) {
            Launcher launcher = this.f19405V;
            if (launcher.getWorkspace() != null) {
                launcher.getWorkspace().getClass();
            }
            if (launcher.isDraggingEnabled()) {
                boolean z6 = view instanceof B3.f;
                X0 x02 = this.f19407a0;
                if (z6) {
                    B3.f fVar = (B3.f) view;
                    if (fVar.getTag() != null) {
                        WidgetImageView widgetImageView = (WidgetImageView) fVar.findViewById(R.id.widget_preview);
                        Q2 q22 = (Q2) fVar.getTag();
                        if (widgetImageView.getBitmap() != null) {
                            Rect bitmapBounds = widgetImageView.getBitmapBounds();
                            Objects.toString(bitmapBounds);
                            boolean z7 = q22 instanceof B3.c;
                            if (z7) {
                                B3.c cVar = (B3.c) q22;
                                int[] M02 = launcher.getWorkspace().M0(cVar, true);
                                Bitmap bitmap = widgetImageView.getBitmap();
                                int min = Math.min((int) (bitmap.getWidth() * 1.25f), M02[0]);
                                int[] iArr = new int[1];
                                i7 = getWidgetPreviewLoader().a(this.f19405V, cVar.f538D, min, null, iArr);
                                if (iArr[0] < bitmap.getWidth()) {
                                    int width3 = (bitmap.getWidth() - iArr[0]) / 2;
                                    if (bitmap.getWidth() > widgetImageView.getWidth()) {
                                        width3 = (widgetImageView.getWidth() * width3) / bitmap.getWidth();
                                    }
                                    bitmapBounds.left += width3;
                                    bitmapBounds.right -= width3;
                                }
                                f8 = bitmapBounds.width();
                                width2 = i7.getWidth();
                            } else {
                                i7 = f3.i(x02.s(((b) fVar.getTag()).f536C), launcher);
                                q22.f18364r = 1;
                                q22.f18363q = 1;
                                f8 = launcher.getDeviceProfile().f17776G;
                                width2 = i7.getWidth();
                            }
                            float f9 = f8 / width2;
                            Bitmap bitmap2 = i7;
                            if (z7) {
                                int i9 = ((B3.c) q22).f537C;
                            }
                            Objects.toString(bitmapBounds);
                            launcher.lockScreenOrientation();
                            Workspace workspace = launcher.getWorkspace();
                            workspace.getClass();
                            Objects.toString(q22);
                            Objects.toString(bitmap2);
                            workspace.M0(q22, false);
                            this.f19406W.m(widgetImageView, bitmap2, this, q22, bitmapBounds, f9);
                            bitmap2.recycle();
                            if (launcher.getDragController().f17973f) {
                                launcher.enterSpringLoadedDragMode();
                            }
                        }
                    }
                    z5 = false;
                } else {
                    if (view instanceof y) {
                        y yVar = (y) view;
                        Q2 q23 = (Q2) yVar.getTag();
                        Rect rect = new Rect(0, 0, yVar.getWidth(), yVar.getHeight());
                        rect.toString();
                        boolean z8 = q23 instanceof B3.c;
                        if (z8) {
                            B3.c cVar2 = (B3.c) q23;
                            int[] M03 = launcher.getWorkspace().M0(cVar2, true);
                            i6 = f3.d(yVar);
                            if (i6 != null) {
                                f7 = 1.0f;
                                Bitmap bitmap3 = i6;
                                if (z8) {
                                    int i10 = ((B3.c) q23).f537C;
                                }
                                rect.toString();
                                launcher.lockScreenOrientation();
                                Workspace workspace2 = launcher.getWorkspace();
                                workspace2.getClass();
                                Objects.toString(q23);
                                Objects.toString(bitmap3);
                                workspace2.M0(q23, false);
                                this.f19406W.m(yVar, bitmap3, this, q23, rect, f7);
                            } else {
                                int[] iArr2 = new int[1];
                                i6 = getWidgetPreviewLoader().a(this.f19405V, cVar2.f538D, Math.min((int) (rect.width() * 1.25f), M03[0]), null, iArr2);
                                if (iArr2[0] < rect.width()) {
                                    int width4 = (rect.width() - iArr2[0]) / 2;
                                    if (rect.width() > yVar.getWidth()) {
                                        width4 = (yVar.getWidth() * width4) / rect.width();
                                    }
                                    rect.left += width4;
                                    rect.right -= width4;
                                }
                                f6 = rect.width();
                                width = i6.getWidth();
                            }
                        } else {
                            if ((q23 instanceof b) && (activityInfo = ((b) q23).f536C) != null && (s4 = x02.s(activityInfo)) != null) {
                                i6 = f3.i(s4, launcher);
                                q23.f18364r = 1;
                                q23.f18363q = 1;
                                f6 = launcher.getDeviceProfile().f17776G;
                                width = i6.getWidth();
                            }
                            z5 = false;
                        }
                        f7 = f6 / width;
                        Bitmap bitmap32 = i6;
                        if (z8) {
                        }
                        rect.toString();
                        launcher.lockScreenOrientation();
                        Workspace workspace22 = launcher.getWorkspace();
                        workspace22.getClass();
                        Objects.toString(q23);
                        Objects.toString(bitmap32);
                        workspace22.M0(q23, false);
                        this.f19406W.m(yVar, bitmap32, this, q23, rect, f7);
                    } else {
                        Objects.toString(view);
                    }
                    if (launcher.getDragController().f17973f) {
                    }
                }
                if (z5 && (view.getTag() instanceof B3.c)) {
                    i iVar = new i(launcher, view);
                    B3.c cVar3 = iVar.f568p;
                    C1561c2 c1561c2 = cVar3.f538D;
                    if (!c1561c2.f17849k) {
                        Bundle a6 = i.a(launcher, cVar3);
                        if (((AppWidgetProviderInfo) c1561c2).configure != null) {
                            cVar3.f540F = a6;
                        } else {
                            g gVar = new g(iVar, c1561c2, a6, i8);
                            iVar.f564l = gVar;
                            iVar.f563k = new h(iVar, c1561c2);
                            iVar.f566n.post(gVar);
                        }
                    }
                    launcher.getDragController().f17979m.add(iVar);
                }
                return z5;
            }
        }
        return false;
    }

    @Override // com.luutinhit.launcher6.InterfaceC1624m0
    public final boolean r() {
        return true;
    }

    public void setDarkMode(boolean z5) {
        int i6;
        this.f19417l0 = z5;
        LinearLayoutRound linearLayoutRound = this.f19418m0;
        if (linearLayoutRound != null) {
            if (z5) {
                i6 = -14935012;
            } else {
                i6 = -2565928;
            }
            linearLayoutRound.setDarkModeBackgroundColor(i6);
        }
        x xVar = this.f19410d0;
        if (xVar != null) {
            xVar.f645s = z5;
        }
    }

    @Override // A3.f
    public void setDragView(View view) {
        super.setDragView(view);
    }

    @Override // com.luutinhit.launcher6.InterfaceC1564d1
    public void setInsets(Rect rect) {
        Rect rect2 = new Rect(0, 0, 0, 0);
        Rect rect3 = this.f19408b0;
        if (!rect2.equals(rect3)) {
            rect3.set(rect2);
            setPadding(0, rect2.top, 0, rect2.bottom);
            setPadding(0, 0, 0, 0);
        }
    }

    public final void setSearchBarBounds(Rect rect) {
        post(new A3.h(5, this));
    }

    @Override // android.view.View
    public void setVisibility(int i6) {
        if (i6 == 0) {
            setAlpha(1.0f);
        } else {
            this.f0.setVisibility(8);
        }
        super.setVisibility(i6);
    }

    @Override // com.luutinhit.launcher6.InterfaceC1624m0
    public final boolean t() {
        return false;
    }

    public final void v(C2119h c2119h) {
        x xVar = this.f19410d0;
        try {
            this.f19413h0 = c2119h;
            xVar.f642p = c2119h;
            RecyclerView recyclerView = this.f19409c0;
            if (recyclerView != null && recyclerView.getAdapter() == xVar) {
                xVar.f();
            }
        } catch (Throwable th) {
            th.getMessage();
        }
    }

    public final void w() {
        SlidingUpWidgetsCellAppStyle slidingUpWidgetsCellAppStyle;
        Launcher launcher = this.f19405V;
        if (launcher != null && (slidingUpWidgetsCellAppStyle = launcher.mWidgetsAppStyle) != null) {
            slidingUpWidgetsCellAppStyle.postOnAnimation(new n(this, 0));
        }
    }

    public final void x() {
        C2119h c2119h = this.f19413h0;
        if (c2119h != null && c2119h.f24065b.size() != this.f19413h0.f24064a.size()) {
            this.f19413h0.a();
            this.f19410d0.f642p = this.f19413h0;
            RecyclerView recyclerView = this.f19409c0;
            if (recyclerView != null) {
                AbstractC2049D adapter = recyclerView.getAdapter();
                x xVar = this.f19410d0;
                if (adapter == xVar) {
                    xVar.f();
                }
            }
        }
        RecyclerView recyclerView2 = this.f19409c0;
        if (recyclerView2 != null && recyclerView2.getAdapter() == null) {
            C2119h c2119h2 = this.f19413h0;
            if (c2119h2 != null) {
                this.f19410d0.f642p = c2119h2;
            }
            x xVar2 = this.f19410d0;
            xVar2.f645s = this.f19417l0;
            this.f19409c0.setAdapter(xVar2);
        }
        View view = this.f19419n0;
        if (view != null) {
            this.f19420o0 = false;
            view.setVisibility(8);
        }
        if (this.f19425t0 != M.f24670x) {
            y();
        }
    }

    public final void y() {
        this.f19425t0 = M.f24670x;
        RecyclerView recyclerView = this.f19409c0;
        if (recyclerView != null) {
            int childCount = recyclerView.getChildCount();
            for (int i6 = 0; i6 < childCount; i6++) {
                z(this.f19409c0.getChildAt(i6));
            }
            this.f19409c0.getRecycledViewPool().a();
        }
    }
}
