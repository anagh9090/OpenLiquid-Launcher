package com.luutinhit.launcher6.leftpage;

import A3.f;
import B3.o;
import C3.b;
import android.content.Context;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.view.View;
import androidx.appcompat.widget.AppCompatButton;
import androidx.viewpager2.widget.ViewPager2;
import com.bumptech.glide.c;
import com.google.android.renderscript.R;
import com.luutinhit.launcher6.InterfaceC1564d1;
import com.luutinhit.launcher6.Launcher;
import com.luutinhit.launcher6.editscreen.FrameLayoutRound;
import com.luutinhit.launcherios.themestudio.j;
import java.util.ArrayList;
import o3.InterfaceC1989e;
import o3.RunnableC1986b;
import o3.ViewOnClickListenerC1988d;
import p3.C2017l;
import r3.C2095c;

/* loaded from: classes.dex */
public class SlidingUpWidgetsAppStyle extends f implements View.OnClickListener, InterfaceC1564d1 {
    public static final /* synthetic */ int f0 = 0;

    /* renamed from: V, reason: collision with root package name */
    public final Launcher f18446V;

    /* renamed from: W, reason: collision with root package name */
    public C2017l f18447W;

    /* renamed from: a0, reason: collision with root package name */
    public ViewPager2 f18448a0;

    /* renamed from: b0, reason: collision with root package name */
    public boolean f18449b0;

    /* renamed from: c0, reason: collision with root package name */
    public FrameLayoutRound f18450c0;

    /* renamed from: d0, reason: collision with root package name */
    public final Rect f18451d0;

    /* renamed from: e0, reason: collision with root package name */
    public InterfaceC1989e f18452e0;

    public SlidingUpWidgetsAppStyle(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f18451d0 = new Rect();
        Launcher launcher = (Launcher) context;
        this.f18446V = launcher;
        this.f18449b0 = launcher.isDarkMode;
    }

    /* JADX WARN: Type inference failed for: r1v0, types: [r3.a, java.lang.Object] */
    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ViewPager2 viewPager2;
        C2095c c2095c;
        InterfaceC1989e interfaceC1989e;
        if (this.f18447W != null && (viewPager2 = this.f18448a0) != null) {
            int currentItem = viewPager2.getCurrentItem();
            ArrayList arrayList = this.f18447W.f23464n;
            if (arrayList != null && currentItem >= 0 && currentItem < arrayList.size()) {
                c2095c = (C2095c) arrayList.get(currentItem);
            } else {
                c2095c = null;
            }
            if (c2095c != null && (interfaceC1989e = this.f18452e0) != null) {
                ViewOnClickListenerC1988d viewOnClickListenerC1988d = (ViewOnClickListenerC1988d) ((o) interfaceC1989e).f582l;
                viewOnClickListenerC1988d.G();
                ?? obj = new Object();
                ArrayList arrayList2 = viewOnClickListenerC1988d.f23340y;
                obj.f23902c = arrayList2.size();
                obj.e = c2095c.f23909b;
                arrayList2.add(obj);
                new Thread(new RunnableC1986b(viewOnClickListenerC1988d, obj, 1)).start();
                viewOnClickListenerC1988d.x();
                viewOnClickListenerC1988d.y();
                viewOnClickListenerC1988d.f23332q.setVisibility(0);
                viewOnClickListenerC1988d.f23331p.setVisibility(0);
            }
        }
    }

    @Override // A3.f, android.view.View
    public final void onFinishInflate() {
        int i6;
        super.onFinishInflate();
        FrameLayoutRound frameLayoutRound = (FrameLayoutRound) findViewById(R.id.left_page_widgets_content);
        this.f18450c0 = frameLayoutRound;
        if (this.f18449b0) {
            i6 = -14935012;
        } else {
            i6 = -2565928;
        }
        frameLayoutRound.setDarkModeBackgroundColor(i6);
        ((AppCompatButton) findViewById(R.id.add_button_widgets_app_style)).setOnClickListener(this);
        ViewPager2 viewPager2 = (ViewPager2) findViewById(R.id.view_pager_widgets_app_style);
        this.f18448a0 = viewPager2;
        viewPager2.setOffscreenPageLimit(1);
        Launcher launcher = this.f18446V;
        int dimensionPixelOffset = launcher.getResources().getDimensionPixelOffset(R.dimen.sliding_up_widgets_app_style_page_margin);
        this.f18448a0.setPageTransformer(new j(launcher.getResources().getDimensionPixelOffset(R.dimen.sliding_up_widgets_app_style_page_offset), dimensionPixelOffset));
        findViewById(R.id.left_page_out_side_widgets_app_style).setOnClickListener(new b(14, this));
    }

    public void setDarkMode(boolean z5) {
        int i6;
        this.f18449b0 = z5;
        FrameLayoutRound frameLayoutRound = this.f18450c0;
        if (frameLayoutRound != null) {
            if (z5) {
                i6 = -14935012;
            } else {
                i6 = -2565928;
            }
            frameLayoutRound.setDarkModeBackgroundColor(i6);
        }
    }

    @Override // com.luutinhit.launcher6.InterfaceC1564d1
    public void setInsets(Rect rect) {
        Rect rect2 = new Rect(0, 0, 0, 0);
        Rect rect3 = this.f18451d0;
        if (!rect2.equals(rect3)) {
            rect3.set(rect2);
            setPadding(0, rect2.top, 0, rect2.bottom);
            setPadding(0, 0, 0, 0);
        }
    }

    public void setOnAddWidgetButtonClickListener(InterfaceC1989e interfaceC1989e) {
        this.f18452e0 = interfaceC1989e;
    }

    public void setWidgetsAppStyleList(ArrayList<C2095c> arrayList) {
        C2017l c2017l = new C2017l(arrayList);
        this.f18447W = c2017l;
        this.f18448a0.setAdapter(c2017l);
    }

    public final void v() {
        ViewPager2 viewPager2 = this.f18448a0;
        if (viewPager2 != null) {
            viewPager2.setAdapter(null);
            ViewPager2 viewPager22 = this.f18448a0;
            Object obj = viewPager22.f6574w.f1536l;
            viewPager22.b(0, false);
        }
        this.f18447W = null;
        try {
            c.b(getContext().getApplicationContext()).e(20);
        } catch (Throwable unused) {
        }
    }
}
