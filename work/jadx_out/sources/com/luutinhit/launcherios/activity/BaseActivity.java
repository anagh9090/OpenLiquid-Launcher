package com.luutinhit.launcherios.activity;

import O.C0075h;
import android.annotation.SuppressLint;
import android.os.Build;
import android.os.Bundle;
import android.view.View;
import android.view.ViewParent;
import android.view.Window;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.widget.NestedScrollView;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.renderscript.R;
import com.luutinhit.launcher6.util.BackCircleView;
import com.luutinhit.launcher6.util.RealTimeBlurView;
import com.luutinhit.launcher6.util.overscroll.OverScrollLayout;
import java.util.Objects;
import java.util.WeakHashMap;
import x3.InterfaceC2238f;

@SuppressLint({"Registered"})
/* loaded from: classes.dex */
public class BaseActivity extends AppCompatActivity {

    /* renamed from: J, reason: collision with root package name */
    public static final /* synthetic */ int f19691J = 0;

    /* renamed from: G, reason: collision with root package name */
    public View f19692G;

    /* renamed from: H, reason: collision with root package name */
    public TextView f19693H;

    /* renamed from: I, reason: collision with root package name */
    public RealTimeBlurView f19694I;

    public final void F() {
        RealTimeBlurView realTimeBlurView = this.f19694I;
        if (realTimeBlurView != null) {
            realTimeBlurView.j();
            RealTimeBlurView realTimeBlurView2 = this.f19694I;
            Objects.requireNonNull(realTimeBlurView2);
            realTimeBlurView2.post(new B3.l(25, realTimeBlurView2));
        }
    }

    public final void G() {
        try {
            super.onBackPressed();
        } catch (Throwable unused) {
            finish();
        }
    }

    public final void H(View view, boolean z5) {
        int i6;
        if (Build.VERSION.SDK_INT >= 23) {
            View decorView = getWindow().getDecorView();
            if (z5) {
                i6 = 12290;
            } else {
                i6 = 4098;
            }
            decorView.setSystemUiVisibility(i6);
        }
        if (view == null) {
            return;
        }
        C0075h c0075h = new C0075h(5);
        WeakHashMap weakHashMap = O.S.f2213a;
        O.I.m(view, c0075h);
    }

    public final void I(boolean z5) {
        int i6;
        View view = this.f19692G;
        if (view instanceof BackCircleView) {
            ((BackCircleView) view).setDarkMode(z5);
        }
        TextView textView = this.f19693H;
        if (textView != null) {
            if (z5) {
                i6 = -1;
            } else {
                i6 = -16777216;
            }
            textView.setTextColor(i6);
        }
    }

    public final void J(final RealTimeBlurView realTimeBlurView, View view, View... viewArr) {
        this.f19694I = realTimeBlurView;
        if (realTimeBlurView != null) {
            if (view != null) {
                realTimeBlurView.setBlurredView(view);
            }
            if (viewArr.length > 0) {
                realTimeBlurView.f19251A = viewArr;
                realTimeBlurView.o(true);
                B3.p pVar = null;
                C1683f c1683f = null;
                InterfaceC2238f interfaceC2238f = null;
                for (View view2 : viewArr) {
                    if (view2 != null) {
                        if (view2 instanceof RecyclerView) {
                            if (pVar == null) {
                                pVar = new B3.p(4, realTimeBlurView);
                            }
                            ((RecyclerView) view2).m(pVar);
                        } else if (view2 instanceof NestedScrollView) {
                            if (c1683f == null) {
                                c1683f = new C1683f(realTimeBlurView);
                            }
                            ((NestedScrollView) view2).setOnScrollChangeListener(c1683f);
                        }
                        ViewParent parent = view2.getParent();
                        while (true) {
                            if (!(parent instanceof View)) {
                                break;
                            }
                            if (parent instanceof OverScrollLayout) {
                                if (interfaceC2238f == null) {
                                    interfaceC2238f = new InterfaceC2238f() { // from class: com.luutinhit.launcherios.activity.g
                                        @Override // x3.InterfaceC2238f
                                        public final void a(int i6, int i7, int i8, int i9) {
                                            int i10 = BaseActivity.f19691J;
                                            RealTimeBlurView.this.j();
                                        }
                                    };
                                }
                                ((OverScrollLayout) parent).setOnScrollChangedListener(interfaceC2238f);
                            } else if (parent == view) {
                                break;
                            } else {
                                parent = parent.getParent();
                            }
                        }
                    }
                }
            }
        }
    }

    public final void K(int i6) {
        TextView textView = this.f19693H;
        if (textView != null) {
            textView.setText(i6);
        }
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        try {
            super.onBackPressed();
            overridePendingTransition(R.anim.left_to_right_enter, R.anim.left_to_right);
        } catch (Throwable unused) {
            finish();
        }
    }

    @Override // androidx.appcompat.app.AppCompatActivity, android.app.Activity, android.view.Window.Callback
    public final void onContentChanged() {
        this.f19692G = findViewById(R.id.action_back);
        this.f19693H = (TextView) findViewById(R.id.action_bar_label);
        View view = this.f19692G;
        if (view != null) {
            view.setOnClickListener(new ViewOnClickListenerC1682e(this, 0));
        }
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        Window window = getWindow();
        if (window != null) {
            window.setFlags(512, 512);
        }
        super.onCreate(bundle);
    }
}
