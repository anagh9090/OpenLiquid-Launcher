package com.luutinhit.launcher6.appslibrary;

import android.content.Context;
import android.content.SharedPreferences;
import android.graphics.Canvas;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.google.android.renderscript.R;
import com.luutinhit.launcher6.C1558c;
import com.luutinhit.launcher6.Launcher;
import com.luutinhit.launcher6.core.LiquidGlassView;
import com.luutinhit.launcher6.util.TextViewCustomFont;
import java.util.ArrayList;
import java.util.Objects;
import w3.M;
import w3.P;

/* loaded from: classes.dex */
public class AppsLibraryItemFull extends LiquidGlassView implements View.OnClickListener, SharedPreferences.OnSharedPreferenceChangeListener {

    /* renamed from: P0, reason: collision with root package name */
    public final AppsLibraryBubbleTextView f17623P0;

    /* renamed from: Q0, reason: collision with root package name */
    public final AppsLibraryBubbleTextView f17624Q0;

    /* renamed from: R0, reason: collision with root package name */
    public final AppsLibraryBubbleTextView f17625R0;

    /* renamed from: S0, reason: collision with root package name */
    public final AppsLibraryBubbleTextView f17626S0;

    /* renamed from: T0, reason: collision with root package name */
    public final TextViewCustomFont f17627T0;
    public final RectF U0;

    /* renamed from: V0, reason: collision with root package name */
    public String f17628V0;

    /* renamed from: W0, reason: collision with root package name */
    public final Launcher f17629W0;

    /* renamed from: X0, reason: collision with root package name */
    public boolean f17630X0;

    /* renamed from: Y0, reason: collision with root package name */
    public boolean f17631Y0;

    /* renamed from: Z0, reason: collision with root package name */
    public ArrayList f17632Z0;

    /* renamed from: a1, reason: collision with root package name */
    public h f17633a1;

    /* renamed from: b1, reason: collision with root package name */
    public Drawable f17634b1;

    /* renamed from: c1, reason: collision with root package name */
    public boolean f17635c1;

    public AppsLibraryItemFull(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        Launcher launcher;
        this.U0 = new RectF();
        this.f17628V0 = "";
        this.f17630X0 = false;
        this.f17631Y0 = false;
        this.f17635c1 = false;
        LayoutInflater.from(context).inflate(R.layout.apps_library_item_full, (ViewGroup) this, true);
        if (context instanceof Launcher) {
            this.f17629W0 = (Launcher) context;
        }
        this.f17627T0 = (TextViewCustomFont) findViewById(R.id.app_category_title);
        AppsLibraryBubbleTextView appsLibraryBubbleTextView = (AppsLibraryBubbleTextView) findViewById(R.id.app_1);
        this.f17623P0 = appsLibraryBubbleTextView;
        AppsLibraryBubbleTextView appsLibraryBubbleTextView2 = (AppsLibraryBubbleTextView) findViewById(R.id.app_2);
        this.f17624Q0 = appsLibraryBubbleTextView2;
        AppsLibraryBubbleTextView appsLibraryBubbleTextView3 = (AppsLibraryBubbleTextView) findViewById(R.id.app_3);
        this.f17625R0 = appsLibraryBubbleTextView3;
        AppsLibraryBubbleTextView appsLibraryBubbleTextView4 = (AppsLibraryBubbleTextView) findViewById(R.id.app_4);
        this.f17626S0 = appsLibraryBubbleTextView4;
        k0();
        if (Launcher.isUseLiquidGlass && (launcher = this.f17629W0) != null && launcher.getLiquidGlassBackdropManager() != null) {
            setBackdropManager(this.f17629W0.getLiquidGlassBackdropManager());
        }
        appsLibraryBubbleTextView.setOnClickListener(this);
        appsLibraryBubbleTextView2.setOnClickListener(this);
        appsLibraryBubbleTextView3.setOnClickListener(this);
        appsLibraryBubbleTextView4.setOnClickListener(this);
    }

    @Override // com.luutinhit.launcher6.core.LiquidGlassView
    public final void b0() {
        super.b0();
        j0(false);
    }

    @Override // com.luutinhit.launcher6.core.LiquidGlassView
    public final void d0() {
        Launcher launcher;
        if (B() && getBackdropManager() == null && getBackdropBitmap() == null && (launcher = this.f17629W0) != null && launcher.getLiquidGlassBackdropManager() != null) {
            setBackdropManager(this.f17629W0.getLiquidGlassBackdropManager());
        }
        super.d0();
        if (!Launcher.isUseLiquidGlass) {
            k0();
            invalidate();
        }
    }

    @Override // com.luutinhit.launcher6.core.LiquidGlassView, android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        if (!B()) {
            if (!Launcher.isUseLiquidGlass) {
                if (this.f17634b1 == null) {
                    k0();
                }
                Drawable drawable = this.f17634b1;
                if (drawable != null) {
                    drawable.setBounds(0, 0, getWidth(), getWidth());
                    this.f17634b1.draw(canvas);
                }
            } else if (P.f24692b.f24683j == 1 || P.f24692b.f24683j == 2) {
                u(canvas, getGlassLeft(), getGlassTop());
            } else {
                Drawable drawable2 = this.f17634b1;
                if (drawable2 != null) {
                    drawable2.setBounds(0, 0, getWidth(), getWidth());
                    this.f17634b1.draw(canvas);
                }
            }
            super.dispatchDraw(canvas);
            return;
        }
        AppsLibraryBubbleTextView appsLibraryBubbleTextView = this.f17623P0;
        if (appsLibraryBubbleTextView != null) {
            drawChild(canvas, appsLibraryBubbleTextView, getDrawingTime());
        }
        AppsLibraryBubbleTextView appsLibraryBubbleTextView2 = this.f17624Q0;
        if (appsLibraryBubbleTextView2 != null) {
            drawChild(canvas, appsLibraryBubbleTextView2, getDrawingTime());
        }
        AppsLibraryBubbleTextView appsLibraryBubbleTextView3 = this.f17625R0;
        if (appsLibraryBubbleTextView3 != null) {
            drawChild(canvas, appsLibraryBubbleTextView3, getDrawingTime());
        }
        AppsLibraryBubbleTextView appsLibraryBubbleTextView4 = this.f17626S0;
        if (appsLibraryBubbleTextView4 != null) {
            drawChild(canvas, appsLibraryBubbleTextView4, getDrawingTime());
        }
        TextViewCustomFont textViewCustomFont = this.f17627T0;
        if (textViewCustomFont != null && textViewCustomFont.getVisibility() == 0) {
            drawChild(canvas, this.f17627T0, getDrawingTime());
        }
    }

    @Override // com.luutinhit.launcher6.core.LiquidGlassView
    public int getGlassHeight() {
        RectF rectF = this.U0;
        if (rectF.isEmpty()) {
            return getWidth();
        }
        return (int) rectF.height();
    }

    @Override // com.luutinhit.launcher6.core.LiquidGlassView
    public float getGlassLeft() {
        RectF rectF = this.U0;
        if (rectF.isEmpty()) {
            return 0.0f;
        }
        return rectF.left;
    }

    @Override // com.luutinhit.launcher6.core.LiquidGlassView
    public float getGlassTop() {
        RectF rectF = this.U0;
        if (rectF.isEmpty()) {
            return 0.0f;
        }
        return rectF.top;
    }

    @Override // com.luutinhit.launcher6.core.LiquidGlassView
    public int getGlassWidth() {
        RectF rectF = this.U0;
        if (rectF.isEmpty()) {
            return getWidth();
        }
        return (int) rectF.width();
    }

    public final void i0(ArrayList arrayList, boolean z5) {
        this.f17631Y0 = z5;
        this.f17632Z0 = arrayList;
        AppsLibraryBubbleTextView appsLibraryBubbleTextView = this.f17623P0;
        appsLibraryBubbleTextView.setTag(null);
        appsLibraryBubbleTextView.A0();
        AppsLibraryBubbleTextView appsLibraryBubbleTextView2 = this.f17624Q0;
        appsLibraryBubbleTextView2.setTag(null);
        appsLibraryBubbleTextView2.A0();
        AppsLibraryBubbleTextView appsLibraryBubbleTextView3 = this.f17625R0;
        appsLibraryBubbleTextView3.setTag(null);
        appsLibraryBubbleTextView3.A0();
        AppsLibraryBubbleTextView appsLibraryBubbleTextView4 = this.f17626S0;
        appsLibraryBubbleTextView4.setTag(null);
        appsLibraryBubbleTextView4.A0();
        this.f17630X0 = false;
        if (z5) {
            setOnClickListener(this);
            appsLibraryBubbleTextView.z0();
            appsLibraryBubbleTextView2.z0();
            appsLibraryBubbleTextView3.z0();
            appsLibraryBubbleTextView4.z0();
            return;
        }
        setOnClickListener(null);
        setClickable(false);
        if (arrayList != null) {
            int size = arrayList.size();
            if (size > 4) {
                appsLibraryBubbleTextView.setTag(arrayList.get(0));
                appsLibraryBubbleTextView.k0((C1558c) arrayList.get(0));
                appsLibraryBubbleTextView2.setTag(arrayList.get(1));
                appsLibraryBubbleTextView2.k0((C1558c) arrayList.get(1));
                appsLibraryBubbleTextView3.setTag(arrayList.get(2));
                appsLibraryBubbleTextView3.k0((C1558c) arrayList.get(2));
                appsLibraryBubbleTextView4.setTag(arrayList.get(3));
                appsLibraryBubbleTextView4.y0(arrayList);
                String str = this.f17628V0;
                appsLibraryBubbleTextView4.f17617F1 = arrayList;
                appsLibraryBubbleTextView4.f17618G1 = str;
                h hVar = appsLibraryBubbleTextView4.f17616E1;
                if (hVar != null) {
                    hVar.d(str, arrayList);
                }
                this.f17630X0 = true;
                return;
            }
            if (size > 0) {
                appsLibraryBubbleTextView.setTag(arrayList.get(0));
                appsLibraryBubbleTextView.k0((C1558c) arrayList.get(0));
                if (size > 1) {
                    appsLibraryBubbleTextView2.setTag(arrayList.get(1));
                    appsLibraryBubbleTextView2.k0((C1558c) arrayList.get(1));
                }
                if (size > 2) {
                    appsLibraryBubbleTextView3.setTag(arrayList.get(2));
                    appsLibraryBubbleTextView3.k0((C1558c) arrayList.get(2));
                }
                if (size > 3) {
                    appsLibraryBubbleTextView4.setTag(arrayList.get(3));
                    appsLibraryBubbleTextView4.k0((C1558c) arrayList.get(3));
                }
            }
        }
    }

    public final void j0(boolean z5) {
        if (M.K()) {
            AppsLibraryBubbleTextView appsLibraryBubbleTextView = this.f17626S0;
            AppsLibraryBubbleTextView appsLibraryBubbleTextView2 = this.f17625R0;
            AppsLibraryBubbleTextView appsLibraryBubbleTextView3 = this.f17624Q0;
            AppsLibraryBubbleTextView appsLibraryBubbleTextView4 = this.f17623P0;
            if (z5) {
                if (appsLibraryBubbleTextView4 != null) {
                    appsLibraryBubbleTextView4.u0();
                }
                if (appsLibraryBubbleTextView3 != null) {
                    appsLibraryBubbleTextView3.u0();
                }
                if (appsLibraryBubbleTextView2 != null) {
                    appsLibraryBubbleTextView2.u0();
                }
                if (appsLibraryBubbleTextView != null) {
                    appsLibraryBubbleTextView.u0();
                    return;
                }
                return;
            }
            if (appsLibraryBubbleTextView4 != null) {
                appsLibraryBubbleTextView4.v0();
            }
            if (appsLibraryBubbleTextView3 != null) {
                appsLibraryBubbleTextView3.v0();
            }
            if (appsLibraryBubbleTextView2 != null) {
                appsLibraryBubbleTextView2.v0();
            }
            if (appsLibraryBubbleTextView != null) {
                appsLibraryBubbleTextView.v0();
            }
        }
    }

    public final void k0() {
        int i6;
        Launcher launcher = this.f17629W0;
        if (launcher != null && launcher.isDarkMode) {
            i6 = R.drawable.icon_apps_library_background_dark;
        } else {
            i6 = R.drawable.icon_apps_library_background;
        }
        this.f17634b1 = getContext().getDrawable(i6);
    }

    @Override // com.luutinhit.launcher6.core.LiquidGlassView, android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        boolean B5 = B();
        Launcher launcher = this.f17629W0;
        if (B5 && getBackdropManager() == null && getBackdropBitmap() == null && launcher != null && launcher.getLiquidGlassBackdropManager() != null) {
            setBackdropManager(launcher.getLiquidGlassBackdropManager());
        }
        super.onAttachedToWindow();
        if (launcher != null && !this.f17635c1) {
            launcher.getTinyDB().k(this);
            this.f17635c1 = true;
            k0();
        }
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        boolean z5 = this.f17631Y0;
        Launcher launcher = this.f17629W0;
        if (z5) {
            if (launcher != null) {
                y.f(launcher, new B3.o(this, 2));
                return;
            }
            return;
        }
        if (view != null && view.getTag() != null) {
            if (view.getId() == R.id.app_4 && this.f17630X0) {
                AppsLibraryBubbleTextView appsLibraryBubbleTextView = this.f17626S0;
                if (appsLibraryBubbleTextView.f17616E1 == null) {
                    appsLibraryBubbleTextView.f17616E1 = new h(appsLibraryBubbleTextView.getContext());
                }
                ArrayList arrayList = appsLibraryBubbleTextView.f17617F1;
                if (arrayList != null) {
                    h hVar = appsLibraryBubbleTextView.f17616E1;
                    String str = appsLibraryBubbleTextView.f17618G1;
                    if (str == null) {
                        str = "";
                    }
                    hVar.d(str, arrayList);
                }
                if (appsLibraryBubbleTextView.f17616E1.getParent() == null) {
                    appsLibraryBubbleTextView.f17616E1.b();
                    return;
                } else {
                    Objects.toString(appsLibraryBubbleTextView.f17616E1);
                    Objects.toString(appsLibraryBubbleTextView.f17616E1.getParent());
                    return;
                }
            }
            launcher.startAppShortcutOrInfoActivity(view);
        }
    }

    @Override // com.luutinhit.launcher6.core.LiquidGlassView, android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        Launcher launcher = this.f17629W0;
        if (launcher != null && this.f17635c1) {
            launcher.getTinyDB().l(this);
            this.f17635c1 = false;
        }
        super.onDetachedFromWindow();
    }

    @Override // com.luutinhit.launcher6.core.LiquidGlassView, android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z5, int i6, int i7, int i8, int i9) {
        int i10;
        int width = getWidth();
        int i11 = width / 2;
        Launcher launcher = this.f17629W0;
        if (launcher != null) {
            i10 = launcher.getDeviceProfile().f17774E / 3;
        } else {
            i10 = 8;
        }
        float f6 = width;
        this.U0.set(0.0f, 0.0f, f6, f6);
        AppsLibraryBubbleTextView appsLibraryBubbleTextView = this.f17623P0;
        if (appsLibraryBubbleTextView != null) {
            appsLibraryBubbleTextView.layout(0, 0, i11, i11);
        }
        AppsLibraryBubbleTextView appsLibraryBubbleTextView2 = this.f17624Q0;
        if (appsLibraryBubbleTextView2 != null) {
            appsLibraryBubbleTextView2.layout(i11, 0, width, i11);
        }
        AppsLibraryBubbleTextView appsLibraryBubbleTextView3 = this.f17625R0;
        if (appsLibraryBubbleTextView3 != null) {
            appsLibraryBubbleTextView3.layout(0, i11, i11, width);
        }
        AppsLibraryBubbleTextView appsLibraryBubbleTextView4 = this.f17626S0;
        if (appsLibraryBubbleTextView4 != null) {
            appsLibraryBubbleTextView4.layout(i11, i11, width, width);
        }
        TextViewCustomFont textViewCustomFont = this.f17627T0;
        if (textViewCustomFont != null && textViewCustomFont.getVisibility() == 0) {
            int i12 = i10 + width;
            TextViewCustomFont textViewCustomFont2 = this.f17627T0;
            textViewCustomFont2.layout(0, i12, width, textViewCustomFont2.getMeasuredHeight() + i12);
        }
        if (z5 && Launcher.isUseLiquidGlass) {
            G();
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i6, int i7) {
        int i8;
        int size = View.MeasureSpec.getSize(i6);
        Launcher launcher = this.f17629W0;
        if (launcher != null) {
            i8 = launcher.getDeviceProfile().f17774E / 3;
        } else {
            i8 = 8;
        }
        int i9 = 0;
        TextViewCustomFont textViewCustomFont = this.f17627T0;
        if (textViewCustomFont != null) {
            textViewCustomFont.measure(View.MeasureSpec.makeMeasureSpec(size, 1073741824), View.MeasureSpec.makeMeasureSpec(0, 0));
        }
        if (textViewCustomFont != null && textViewCustomFont.getVisibility() == 0) {
            i9 = textViewCustomFont.getMeasuredHeight() + i8;
        }
        int i10 = size / 2;
        int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(i10, 1073741824);
        int makeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(i10, 1073741824);
        AppsLibraryBubbleTextView appsLibraryBubbleTextView = this.f17623P0;
        if (appsLibraryBubbleTextView != null) {
            appsLibraryBubbleTextView.measure(makeMeasureSpec, makeMeasureSpec2);
        }
        AppsLibraryBubbleTextView appsLibraryBubbleTextView2 = this.f17624Q0;
        if (appsLibraryBubbleTextView2 != null) {
            appsLibraryBubbleTextView2.measure(makeMeasureSpec, makeMeasureSpec2);
        }
        AppsLibraryBubbleTextView appsLibraryBubbleTextView3 = this.f17625R0;
        if (appsLibraryBubbleTextView3 != null) {
            appsLibraryBubbleTextView3.measure(makeMeasureSpec, makeMeasureSpec2);
        }
        AppsLibraryBubbleTextView appsLibraryBubbleTextView4 = this.f17626S0;
        if (appsLibraryBubbleTextView4 != null) {
            appsLibraryBubbleTextView4.measure(makeMeasureSpec, makeMeasureSpec2);
        }
        setMeasuredDimension(size, i9 + size);
    }

    @Override // android.content.SharedPreferences.OnSharedPreferenceChangeListener
    public final void onSharedPreferenceChanged(SharedPreferences sharedPreferences, String str) {
        if (str != null && str.equals("dark_mode")) {
            k0();
            invalidate();
        }
    }

    public void setApps(ArrayList<C1558c> arrayList) {
        i0(arrayList, false);
    }

    public void setTitle(String str) {
        this.f17628V0 = str;
        this.f17627T0.setText(str);
    }
}
