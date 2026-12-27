package com.google.android.material.datepicker;

import O.I;
import O.S;
import O.q0;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Rect;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.InsetDrawable;
import android.graphics.drawable.StateListDrawable;
import android.os.Build;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.fragment.app.DialogInterfaceOnCancelListenerC0195l;
import com.google.android.material.internal.CheckableImageButton;
import com.google.android.renderscript.R;
import java.util.Calendar;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.WeakHashMap;

/* loaded from: classes.dex */
public final class o<S> extends DialogInterfaceOnCancelListenerC0195l {

    /* renamed from: A0, reason: collision with root package name */
    public int f16204A0;

    /* renamed from: B0, reason: collision with root package name */
    public CharSequence f16205B0;

    /* renamed from: C0, reason: collision with root package name */
    public int f16206C0;

    /* renamed from: D0, reason: collision with root package name */
    public CharSequence f16207D0;

    /* renamed from: E0, reason: collision with root package name */
    public CheckableImageButton f16208E0;

    /* renamed from: F0, reason: collision with root package name */
    public P2.g f16209F0;

    /* renamed from: G0, reason: collision with root package name */
    public Button f16210G0;

    /* renamed from: H0, reason: collision with root package name */
    public boolean f16211H0;

    /* renamed from: q0, reason: collision with root package name */
    public final LinkedHashSet f16212q0;

    /* renamed from: r0, reason: collision with root package name */
    public final LinkedHashSet f16213r0;

    /* renamed from: s0, reason: collision with root package name */
    public int f16214s0;

    /* renamed from: t0, reason: collision with root package name */
    public v f16215t0;

    /* renamed from: u0, reason: collision with root package name */
    public b f16216u0;

    /* renamed from: v0, reason: collision with root package name */
    public l f16217v0;

    /* renamed from: w0, reason: collision with root package name */
    public int f16218w0;

    /* renamed from: x0, reason: collision with root package name */
    public CharSequence f16219x0;

    /* renamed from: y0, reason: collision with root package name */
    public boolean f16220y0;

    /* renamed from: z0, reason: collision with root package name */
    public int f16221z0;

    public o() {
        new LinkedHashSet();
        new LinkedHashSet();
        this.f16212q0 = new LinkedHashSet();
        this.f16213r0 = new LinkedHashSet();
    }

    public static int W(Context context) {
        Resources resources = context.getResources();
        int dimensionPixelOffset = resources.getDimensionPixelOffset(R.dimen.mtrl_calendar_content_padding);
        Calendar b2 = y.b();
        b2.set(5, 1);
        Calendar a6 = y.a(b2);
        a6.get(2);
        a6.get(1);
        int maximum = a6.getMaximum(7);
        a6.getActualMaximum(5);
        a6.getTimeInMillis();
        int dimensionPixelSize = resources.getDimensionPixelSize(R.dimen.mtrl_calendar_day_width) * maximum;
        return ((maximum - 1) * resources.getDimensionPixelOffset(R.dimen.mtrl_calendar_month_horizontal_padding)) + dimensionPixelSize + (dimensionPixelOffset * 2);
    }

    public static boolean X(Context context, int i6) {
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(e2.e.L(R.attr.materialCalendarStyle, context, l.class.getCanonicalName()), new int[]{i6});
        boolean z5 = obtainStyledAttributes.getBoolean(0, false);
        obtainStyledAttributes.recycle();
        return z5;
    }

    /* JADX WARN: Type inference failed for: r0v2, types: [java.lang.Object, com.google.android.material.datepicker.a] */
    @Override // androidx.fragment.app.DialogInterfaceOnCancelListenerC0195l, androidx.fragment.app.o
    public final void D(Bundle bundle) {
        super.D(bundle);
        bundle.putInt("OVERRIDE_THEME_RES_ID", this.f16214s0);
        q qVar = null;
        bundle.putParcelable("DATE_SELECTOR_KEY", null);
        b bVar = this.f16216u0;
        ?? obj = new Object();
        int i6 = C1549a.f16163b;
        int i7 = C1549a.f16163b;
        long j6 = bVar.f16165k.f16229p;
        long j7 = bVar.f16166l.f16229p;
        obj.f16164a = Long.valueOf(bVar.f16168n.f16229p);
        q qVar2 = this.f16217v0.f0;
        if (qVar2 != null) {
            obj.f16164a = Long.valueOf(qVar2.f16229p);
        }
        Bundle bundle2 = new Bundle();
        bundle2.putParcelable("DEEP_COPY_VALIDATOR_KEY", bVar.f16167m);
        q d6 = q.d(j6);
        q d7 = q.d(j7);
        d dVar = (d) bundle2.getParcelable("DEEP_COPY_VALIDATOR_KEY");
        Long l2 = obj.f16164a;
        if (l2 != null) {
            qVar = q.d(l2.longValue());
        }
        bundle.putParcelable("CALENDAR_CONSTRAINTS_KEY", new b(d6, d7, dVar, qVar));
        bundle.putInt("TITLE_TEXT_RES_ID_KEY", this.f16218w0);
        bundle.putCharSequence("TITLE_TEXT_KEY", this.f16219x0);
        bundle.putInt("POSITIVE_BUTTON_TEXT_RES_ID_KEY", this.f16204A0);
        bundle.putCharSequence("POSITIVE_BUTTON_TEXT_KEY", this.f16205B0);
        bundle.putInt("NEGATIVE_BUTTON_TEXT_RES_ID_KEY", this.f16206C0);
        bundle.putCharSequence("NEGATIVE_BUTTON_TEXT_KEY", this.f16207D0);
    }

    @Override // androidx.fragment.app.DialogInterfaceOnCancelListenerC0195l, androidx.fragment.app.o
    public final void E() {
        Integer num;
        boolean z5;
        int i6;
        int i7;
        boolean z6;
        boolean z7;
        boolean z8;
        boolean z9;
        q0 q0Var;
        q0 q0Var2;
        super.E();
        Dialog dialog = this.f6154l0;
        if (dialog != null) {
            Window window = dialog.getWindow();
            if (this.f16220y0) {
                window.setLayout(-1, -1);
                window.setBackgroundDrawable(this.f16209F0);
                if (!this.f16211H0) {
                    View findViewById = O().findViewById(R.id.fullscreen_header);
                    if (findViewById.getBackground() instanceof ColorDrawable) {
                        num = Integer.valueOf(((ColorDrawable) findViewById.getBackground()).getColor());
                    } else {
                        num = null;
                    }
                    int i8 = Build.VERSION.SDK_INT;
                    if (num != null && num.intValue() != 0) {
                        z5 = false;
                    } else {
                        z5 = true;
                    }
                    int u4 = e5.b.u(window.getContext(), android.R.attr.colorBackground, -16777216);
                    if (z5) {
                        num = Integer.valueOf(u4);
                    }
                    android.support.v4.media.session.i.G(window, false);
                    Context context = window.getContext();
                    if (i8 < 23) {
                        i6 = H.a.i(e5.b.u(context, android.R.attr.statusBarColor, -16777216), 128);
                    } else {
                        i6 = 0;
                    }
                    Context context2 = window.getContext();
                    if (i8 < 27) {
                        i7 = H.a.i(e5.b.u(context2, android.R.attr.navigationBarColor, -16777216), 128);
                    } else {
                        i7 = 0;
                    }
                    window.setStatusBarColor(i6);
                    window.setNavigationBarColor(i7);
                    int intValue = num.intValue();
                    if (intValue != 0 && H.a.e(intValue) > 0.5d) {
                        z6 = true;
                    } else {
                        z6 = false;
                    }
                    if ((i6 != 0 && H.a.e(i6) > 0.5d) || (i6 == 0 && z6)) {
                        z7 = true;
                    } else {
                        z7 = false;
                    }
                    if (u4 != 0 && H.a.e(u4) > 0.5d) {
                        z8 = true;
                    } else {
                        z8 = false;
                    }
                    if ((i7 != 0 && H.a.e(i7) > 0.5d) || (i7 == 0 && z8)) {
                        z9 = true;
                    } else {
                        z9 = false;
                    }
                    f5.h hVar = new f5.h(window.getDecorView());
                    int i9 = Build.VERSION.SDK_INT;
                    if (i9 >= 35) {
                        q0Var2 = new q0(window, hVar, 1);
                    } else if (i9 >= 30) {
                        q0Var2 = new q0(window, hVar, 1);
                    } else {
                        if (i9 >= 26) {
                            q0Var = new q0(window, hVar, 0);
                        } else if (i9 >= 23) {
                            q0Var = new q0(window, hVar, 0);
                        } else {
                            q0Var = new q0(window, hVar, 0);
                        }
                        q0Var2 = q0Var;
                    }
                    q0Var2.Z(z7);
                    q0Var2.Y(z9);
                    m mVar = new m(findViewById, findViewById.getLayoutParams().height, findViewById.getPaddingTop());
                    WeakHashMap weakHashMap = S.f2213a;
                    I.m(findViewById, mVar);
                    this.f16211H0 = true;
                }
            } else {
                window.setLayout(-2, -2);
                int dimensionPixelOffset = p().getDimensionPixelOffset(R.dimen.mtrl_calendar_dialog_background_inset);
                Rect rect = new Rect(dimensionPixelOffset, dimensionPixelOffset, dimensionPixelOffset, dimensionPixelOffset);
                window.setBackgroundDrawable(new InsetDrawable((Drawable) this.f16209F0, dimensionPixelOffset, dimensionPixelOffset, dimensionPixelOffset, dimensionPixelOffset));
                View decorView = window.getDecorView();
                Dialog dialog2 = this.f6154l0;
                if (dialog2 != null) {
                    decorView.setOnTouchListener(new D2.a(dialog2, rect));
                } else {
                    throw new IllegalStateException("DialogFragment " + this + " does not have a Dialog.");
                }
            }
            N();
            int i10 = this.f16214s0;
            if (i10 != 0) {
                V();
                b bVar = this.f16216u0;
                l lVar = new l();
                Bundle bundle = new Bundle();
                bundle.putInt("THEME_RES_ID_KEY", i10);
                bundle.putParcelable("GRID_SELECTOR_KEY", null);
                bundle.putParcelable("CALENDAR_CONSTRAINTS_KEY", bVar);
                bundle.putParcelable("CURRENT_MONTH_KEY", bVar.f16168n);
                lVar.R(bundle);
                this.f16217v0 = lVar;
                v vVar = lVar;
                if (this.f16208E0.f16264n) {
                    V();
                    b bVar2 = this.f16216u0;
                    v pVar = new p();
                    Bundle bundle2 = new Bundle();
                    bundle2.putInt("THEME_RES_ID_KEY", i10);
                    bundle2.putParcelable("DATE_SELECTOR_KEY", null);
                    bundle2.putParcelable("CALENDAR_CONSTRAINTS_KEY", bVar2);
                    pVar.R(bundle2);
                    vVar = pVar;
                }
                this.f16215t0 = vVar;
                V();
                throw null;
            }
            V();
            throw null;
        }
        throw new IllegalStateException("DialogFragment " + this + " does not have a Dialog.");
    }

    @Override // androidx.fragment.app.DialogInterfaceOnCancelListenerC0195l, androidx.fragment.app.o
    public final void F() {
        this.f16215t0.f16242c0.clear();
        super.F();
    }

    @Override // androidx.fragment.app.DialogInterfaceOnCancelListenerC0195l
    public final Dialog U() {
        Context N5 = N();
        N();
        int i6 = this.f16214s0;
        if (i6 != 0) {
            Dialog dialog = new Dialog(N5, i6);
            Context context = dialog.getContext();
            this.f16220y0 = X(context, android.R.attr.windowFullscreen);
            int L5 = e2.e.L(R.attr.colorSurface, context, o.class.getCanonicalName());
            P2.g gVar = new P2.g(context, null, R.attr.materialCalendarStyle, R.style.Widget_MaterialComponents_MaterialCalendar);
            this.f16209F0 = gVar;
            gVar.i(context);
            this.f16209F0.k(ColorStateList.valueOf(L5));
            P2.g gVar2 = this.f16209F0;
            View decorView = dialog.getWindow().getDecorView();
            WeakHashMap weakHashMap = S.f2213a;
            gVar2.j(I.e(decorView));
            return dialog;
        }
        V();
        throw null;
    }

    public final void V() {
        if (this.f6203q.getParcelable("DATE_SELECTOR_KEY") == null) {
        } else {
            throw new ClassCastException();
        }
    }

    @Override // androidx.fragment.app.DialogInterfaceOnCancelListenerC0195l, android.content.DialogInterface.OnCancelListener
    public final void onCancel(DialogInterface dialogInterface) {
        Iterator it = this.f16212q0.iterator();
        while (it.hasNext()) {
            ((DialogInterface.OnCancelListener) it.next()).onCancel(dialogInterface);
        }
    }

    @Override // androidx.fragment.app.DialogInterfaceOnCancelListenerC0195l, android.content.DialogInterface.OnDismissListener
    public final void onDismiss(DialogInterface dialogInterface) {
        Iterator it = this.f16213r0.iterator();
        while (it.hasNext()) {
            ((DialogInterface.OnDismissListener) it.next()).onDismiss(dialogInterface);
        }
        ViewGroup viewGroup = (ViewGroup) this.f6185P;
        if (viewGroup != null) {
            viewGroup.removeAllViews();
        }
        super.onDismiss(dialogInterface);
    }

    @Override // androidx.fragment.app.DialogInterfaceOnCancelListenerC0195l, androidx.fragment.app.o
    public final void w(Bundle bundle) {
        super.w(bundle);
        if (bundle == null) {
            bundle = this.f6203q;
        }
        this.f16214s0 = bundle.getInt("OVERRIDE_THEME_RES_ID");
        if (bundle.getParcelable("DATE_SELECTOR_KEY") == null) {
            this.f16216u0 = (b) bundle.getParcelable("CALENDAR_CONSTRAINTS_KEY");
            this.f16218w0 = bundle.getInt("TITLE_TEXT_RES_ID_KEY");
            this.f16219x0 = bundle.getCharSequence("TITLE_TEXT_KEY");
            this.f16221z0 = bundle.getInt("INPUT_MODE_KEY");
            this.f16204A0 = bundle.getInt("POSITIVE_BUTTON_TEXT_RES_ID_KEY");
            this.f16205B0 = bundle.getCharSequence("POSITIVE_BUTTON_TEXT_KEY");
            this.f16206C0 = bundle.getInt("NEGATIVE_BUTTON_TEXT_RES_ID_KEY");
            this.f16207D0 = bundle.getCharSequence("NEGATIVE_BUTTON_TEXT_KEY");
            return;
        }
        throw new ClassCastException();
    }

    @Override // androidx.fragment.app.o
    public final View x(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        int i6;
        String string;
        if (this.f16220y0) {
            i6 = R.layout.mtrl_picker_fullscreen;
        } else {
            i6 = R.layout.mtrl_picker_dialog;
        }
        View inflate = layoutInflater.inflate(i6, viewGroup);
        Context context = inflate.getContext();
        if (this.f16220y0) {
            inflate.findViewById(R.id.mtrl_calendar_frame).setLayoutParams(new LinearLayout.LayoutParams(W(context), -2));
        } else {
            inflate.findViewById(R.id.mtrl_calendar_main_pane).setLayoutParams(new LinearLayout.LayoutParams(W(context), -1));
        }
        TextView textView = (TextView) inflate.findViewById(R.id.mtrl_picker_header_selection_text);
        WeakHashMap weakHashMap = S.f2213a;
        boolean z5 = true;
        textView.setAccessibilityLiveRegion(1);
        this.f16208E0 = (CheckableImageButton) inflate.findViewById(R.id.mtrl_picker_header_toggle);
        TextView textView2 = (TextView) inflate.findViewById(R.id.mtrl_picker_title_text);
        CharSequence charSequence = this.f16219x0;
        if (charSequence != null) {
            textView2.setText(charSequence);
        } else {
            textView2.setText(this.f16218w0);
        }
        this.f16208E0.setTag("TOGGLE_BUTTON_TAG");
        CheckableImageButton checkableImageButton = this.f16208E0;
        StateListDrawable stateListDrawable = new StateListDrawable();
        stateListDrawable.addState(new int[]{android.R.attr.state_checked}, c2.a.q(context, R.drawable.material_ic_calendar_black_24dp));
        stateListDrawable.addState(new int[0], c2.a.q(context, R.drawable.material_ic_edit_black_24dp));
        checkableImageButton.setImageDrawable(stateListDrawable);
        CheckableImageButton checkableImageButton2 = this.f16208E0;
        if (this.f16221z0 == 0) {
            z5 = false;
        }
        checkableImageButton2.setChecked(z5);
        S.p(this.f16208E0, null);
        CheckableImageButton checkableImageButton3 = this.f16208E0;
        if (checkableImageButton3.f16264n) {
            string = checkableImageButton3.getContext().getString(R.string.mtrl_picker_toggle_to_calendar_input_mode);
        } else {
            string = checkableImageButton3.getContext().getString(R.string.mtrl_picker_toggle_to_text_input_mode);
        }
        this.f16208E0.setContentDescription(string);
        this.f16208E0.setOnClickListener(new n(this));
        this.f16210G0 = (Button) inflate.findViewById(R.id.confirm_button);
        V();
        throw null;
    }
}
