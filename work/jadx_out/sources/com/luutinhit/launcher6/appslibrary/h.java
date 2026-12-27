package com.luutinhit.launcher6.appslibrary;

import android.animation.ObjectAnimator;
import android.animation.PropertyValuesHolder;
import android.content.Context;
import android.graphics.Rect;
import android.util.SparseArray;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.view.animation.PathInterpolator;
import android.widget.FrameLayout;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.renderscript.R;
import com.luutinhit.launcher6.BubbleTextView;
import com.luutinhit.launcher6.C1552a1;
import com.luutinhit.launcher6.Launcher;
import com.luutinhit.launcher6.LauncherRootView;
import com.luutinhit.launcher6.R0;
import com.luutinhit.launcher6.S1;
import i3.C1831e;
import java.util.ArrayList;
import java.util.Objects;
import w3.AbstractC2180b;
import w3.M;

/* loaded from: classes.dex */
public final class h extends R0 {

    /* renamed from: o, reason: collision with root package name */
    public final Launcher f17708o;

    /* renamed from: p, reason: collision with root package name */
    public final RecyclerView f17709p;

    /* renamed from: q, reason: collision with root package name */
    public final C1831e f17710q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h(Context context) {
        super(context);
        int i6 = 2;
        setId(R.id.apps_library_folder_expand);
        setX(0.0f);
        setY(0.0f);
        setClipChildren(false);
        setClipToPadding(false);
        setClickable(true);
        setFocusable(true);
        Launcher launcher = (Launcher) context;
        this.f17708o = launcher;
        C1552a1 c1552a1 = new C1552a1(launcher.screenWidth, launcher.screenHeight);
        ((FrameLayout.LayoutParams) c1552a1).gravity = 1;
        setLayoutParams(c1552a1);
        RecyclerView recyclerView = new RecyclerView(context, null);
        this.f17709p = recyclerView;
        int i7 = launcher.getDeviceProfile().f17774E;
        setPadding(i7, 0, i7, 0);
        C1552a1 c1552a12 = new C1552a1(launcher.screenWidth - (i7 * 2), -2);
        ((FrameLayout.LayoutParams) c1552a12).gravity = 17;
        addView(recyclerView, c1552a12);
        GridLayoutManager gridLayoutManager = new GridLayoutManager(4);
        gridLayoutManager.f6374K = new f(this, gridLayoutManager);
        recyclerView.setLayoutManager(gridLayoutManager);
        recyclerView.setOverScrollMode(2);
        C1831e c1831e = new C1831e(launcher);
        this.f17710q = c1831e;
        recyclerView.setAdapter(c1831e);
        c1831e.f21849q = this;
        SparseArray sparseArray = BubbleTextView.f16569x1;
        if (AbstractC2180b.q()) {
            recyclerView.m(new B3.p(i6, this));
        }
    }

    public final void a() {
        int i6 = 1;
        if (!(getParent() instanceof LauncherRootView)) {
            return;
        }
        ObjectAnimator c6 = S1.c(this, PropertyValuesHolder.ofFloat("alpha", 0.0f), PropertyValuesHolder.ofFloat("scaleX", 0.3f), PropertyValuesHolder.ofFloat("scaleY", 0.3f));
        c6.setInterpolator(new PathInterpolator(0.33f, 0.89f, 0.55f, 1.0f));
        c6.addListener(new g(this, i6));
        c6.setDuration(368L);
        S1.e(2, this);
        c6.start();
    }

    public final void b() {
        Launcher launcher = this.f17708o;
        launcher.hideAppsLibrary();
        launcher.getLauncherView().addView(this);
        setScaleX(0.3f);
        setScaleY(0.3f);
        setAlpha(0.0f);
        ObjectAnimator c6 = S1.c(this, PropertyValuesHolder.ofFloat("alpha", 1.0f), PropertyValuesHolder.ofFloat("scaleX", 1.0f), PropertyValuesHolder.ofFloat("scaleY", 1.0f));
        c6.setDuration(399L);
        c6.setInterpolator(new PathInterpolator(0.02f, 0.11f, 0.13f, 1.0f));
        c6.addListener(new g(this, 0));
        c6.start();
        SparseArray sparseArray = BubbleTextView.f16569x1;
        if (AbstractC2180b.q() && M.K()) {
            post(new B3.l(8, this));
        }
    }

    public final void c() {
        RecyclerView recyclerView = this.f17709p;
        if (recyclerView != null) {
            int childCount = recyclerView.getChildCount();
            for (int i6 = 0; i6 < childCount; i6++) {
                View childAt = recyclerView.getChildAt(i6);
                if (childAt instanceof BubbleTextView) {
                    ((BubbleTextView) childAt).q0();
                }
            }
            recyclerView.getRecycledViewPool().a();
        }
    }

    public final void d(String str, ArrayList arrayList) {
        Objects.toString(arrayList);
        C1831e c1831e = this.f17710q;
        ArrayList arrayList2 = c1831e.f21847o;
        arrayList2.clear();
        arrayList2.addAll(arrayList);
        c1831e.f21848p = str;
        c1831e.f();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchKeyEventPreIme(KeyEvent keyEvent) {
        Objects.toString(keyEvent);
        if (keyEvent != null && keyEvent.getKeyCode() == 4) {
            a();
            return true;
        }
        return super.dispatchKeyEventPreIme(keyEvent);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        RecyclerView recyclerView;
        Objects.toString(motionEvent);
        if (motionEvent.getAction() == 0 && (recyclerView = this.f17709p) != null) {
            Rect rect = new Rect();
            recyclerView.getGlobalVisibleRect(rect);
            if (!rect.contains((int) motionEvent.getRawX(), (int) motionEvent.getRawY())) {
                a();
            }
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    public final void e(boolean z5) {
        RecyclerView recyclerView = this.f17709p;
        if (recyclerView != null) {
            SparseArray sparseArray = BubbleTextView.f16569x1;
            if (AbstractC2180b.q()) {
                int childCount = recyclerView.getChildCount();
                for (int i6 = 0; i6 < childCount; i6++) {
                    View childAt = recyclerView.getChildAt(i6);
                    if (childAt instanceof BubbleTextView) {
                        BubbleTextView bubbleTextView = (BubbleTextView) childAt;
                        if (z5) {
                            bubbleTextView.u0();
                        } else {
                            bubbleTextView.v0();
                        }
                    }
                }
            }
        }
    }
}
