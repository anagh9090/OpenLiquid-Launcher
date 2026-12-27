package com.luutinhit.launcher6.widget.view;

import A3.f;
import B3.c;
import B3.o;
import C3.b;
import D3.A;
import D3.z;
import E0.a;
import android.content.ComponentName;
import android.content.Context;
import android.content.pm.ActivityInfo;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.view.View;
import androidx.appcompat.widget.AppCompatButton;
import androidx.viewpager.widget.ViewPager;
import com.google.android.renderscript.R;
import com.luutinhit.launcher6.AbstractC1584i1;
import com.luutinhit.launcher6.C1561c2;
import com.luutinhit.launcher6.C1576g1;
import com.luutinhit.launcher6.InterfaceC1564d1;
import com.luutinhit.launcher6.Launcher;
import com.luutinhit.launcher6.RunnableC1668x1;
import com.luutinhit.launcher6.T1;
import com.luutinhit.launcher6.editscreen.ConstraintLayoutRound;
import com.luutinhit.launcher6.l3;
import com.luutinhit.launcher6.widget.WidgetsContainerView;
import java.util.ArrayList;

/* loaded from: classes.dex */
public class SlidingUpWidgetsCellAppStyle extends f implements View.OnClickListener, InterfaceC1564d1 {
    public static final /* synthetic */ int f0 = 0;

    /* renamed from: V, reason: collision with root package name */
    public final Launcher f19577V;

    /* renamed from: W, reason: collision with root package name */
    public ViewPager f19578W;

    /* renamed from: a0, reason: collision with root package name */
    public final Rect f19579a0;

    /* renamed from: b0, reason: collision with root package name */
    public l3 f19580b0;

    /* renamed from: c0, reason: collision with root package name */
    public boolean f19581c0;

    /* renamed from: d0, reason: collision with root package name */
    public ConstraintLayoutRound f19582d0;

    /* renamed from: e0, reason: collision with root package name */
    public A f19583e0;

    public SlidingUpWidgetsCellAppStyle(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f19579a0 = new Rect();
        Launcher launcher = (Launcher) context;
        this.f19577V = launcher;
        this.f19581c0 = launcher.isDarkMode;
    }

    private l3 getWidgetPreviewLoader() {
        if (this.f19580b0 == null) {
            this.f19580b0 = T1.b().f17367c;
        }
        return this.f19580b0;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        A a6 = this.f19583e0;
        if (a6 != null) {
            o oVar = (o) a6;
            oVar.getClass();
            ((WidgetsContainerView) oVar.f582l).B();
        }
    }

    @Override // A3.f, android.view.View
    public final void onFinishInflate() {
        int i6;
        super.onFinishInflate();
        ConstraintLayoutRound constraintLayoutRound = (ConstraintLayoutRound) findViewById(R.id.widgets_content);
        this.f19582d0 = constraintLayoutRound;
        if (this.f19581c0) {
            i6 = -14935012;
        } else {
            i6 = -2565928;
        }
        constraintLayoutRound.setDarkModeBackgroundColor(i6);
        ((AppCompatButton) findViewById(R.id.add_button_widgets_app_style)).setOnClickListener(this);
        ViewPager viewPager = (ViewPager) findViewById(R.id.view_pager_widgets_scroll_container);
        this.f19578W = viewPager;
        if (viewPager != null) {
            viewPager.setOffscreenPageLimit(1);
        }
        findViewById(R.id.out_side_widgets_app_style).setOnClickListener(new b(2, this));
    }

    public void setDarkMode(boolean z5) {
        int i6;
        this.f19581c0 = z5;
        ConstraintLayoutRound constraintLayoutRound = this.f19582d0;
        if (constraintLayoutRound != null) {
            if (z5) {
                i6 = -14935012;
            } else {
                i6 = -2565928;
            }
            constraintLayoutRound.setDarkModeBackgroundColor(i6);
        }
    }

    @Override // com.luutinhit.launcher6.InterfaceC1564d1
    public void setInsets(Rect rect) {
        Rect rect2 = new Rect(0, 0, 0, 0);
        Rect rect3 = this.f19579a0;
        if (!rect2.equals(rect3)) {
            rect3.set(rect2);
            setPadding(0, rect2.top, 0, rect2.bottom);
            setPadding(0, 0, 0, 0);
        }
    }

    public void setOnAddWidgetButtonClickListener(A a6) {
        this.f19583e0 = a6;
    }

    public final void v() {
        ArrayList arrayList;
        ViewPager viewPager = this.f19578W;
        if (viewPager != null) {
            a adapter = viewPager.getAdapter();
            if (adapter instanceof z) {
                z zVar = (z) adapter;
                int i6 = 0;
                while (true) {
                    arrayList = zVar.f1028b;
                    if (i6 >= arrayList.size()) {
                        break;
                    }
                    B3.f fVar = (B3.f) arrayList.get(i6);
                    if (fVar != null) {
                        fVar.a();
                    }
                    i6++;
                }
                arrayList.clear();
            }
            this.f19578W.setAdapter(null);
        }
        l3 l3Var = this.f19580b0;
        if (l3Var != null) {
            l3Var.f18445j.post(new RunnableC1668x1(8, l3Var));
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r7v2, types: [com.luutinhit.launcher6.i1, java.lang.Object, B3.b, com.luutinhit.launcher6.Q2] */
    public final void w(ArrayList arrayList, WidgetsContainerView widgetsContainerView, WidgetsContainerView widgetsContainerView2) {
        if (!arrayList.isEmpty() && getWidgetPreviewLoader() != null) {
            ArrayList arrayList2 = new ArrayList(arrayList.size());
            for (int i6 = 0; i6 < arrayList.size(); i6++) {
                B3.f fVar = new B3.f(this.f19577V);
                fVar.setOnClickListener(widgetsContainerView);
                fVar.setOnLongClickListener(widgetsContainerView2);
                Object obj = arrayList.get(i6);
                if (obj instanceof C1561c2) {
                    C1561c2 c1561c2 = (C1561c2) obj;
                    fVar.setTag(new c(this.f19577V, c1561c2));
                    l3 l3Var = this.f19580b0;
                    C1576g1 c1576g1 = T1.b().e;
                    fVar.f552r = c1561c2;
                    fVar.f549o.setText(com.luutinhit.launcher6.compat.c.f(fVar.getContext()).j(c1561c2));
                    fVar.f550p.setText(String.format(fVar.f551q, Integer.valueOf(Math.min(c1561c2.f17850l, c1576g1.f18280d)), Integer.valueOf(Math.min(c1561c2.f17851m, c1576g1.f18279c))));
                    fVar.f553s = l3Var;
                } else {
                    Object obj2 = arrayList.get(i6);
                    if (obj2 instanceof ResolveInfo) {
                        ResolveInfo resolveInfo = (ResolveInfo) obj2;
                        ActivityInfo activityInfo = resolveInfo.activityInfo;
                        ?? abstractC1584i1 = new AbstractC1584i1();
                        abstractC1584i1.f536C = activityInfo;
                        abstractC1584i1.f17314B = new ComponentName(activityInfo.packageName, activityInfo.name);
                        abstractC1584i1.f18358l = 1;
                        fVar.setTag(abstractC1584i1);
                        PackageManager packageManager = this.f19577V.getPackageManager();
                        l3 l3Var2 = this.f19580b0;
                        fVar.f552r = resolveInfo;
                        fVar.f549o.setText(resolveInfo.loadLabel(packageManager));
                        fVar.f550p.setText(String.format(fVar.f551q, 1, 1));
                        fVar.f553s = l3Var2;
                    }
                }
                fVar.setVisibility(0);
                arrayList2.add(fVar);
            }
            this.f19578W.setAdapter(new z(arrayList2));
        }
    }
}
