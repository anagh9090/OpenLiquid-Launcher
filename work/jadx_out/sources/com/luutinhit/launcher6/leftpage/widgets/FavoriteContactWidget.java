package com.luutinhit.launcher6.leftpage.widgets;

import android.content.Context;
import android.content.Intent;
import android.content.res.TypedArray;
import android.os.Handler;
import android.provider.ContactsContract;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.AnimationUtils;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.gms.internal.ads.Up;
import com.google.android.renderscript.R;
import com.luutinhit.launcher6.Launcher;
import com.luutinhit.launcher6.editscreen.ConstraintLayoutRound;
import com.luutinhit.launcher6.editscreen.LinearLayoutRound;
import com.luutinhit.launcher6.f3;
import com.luutinhit.launcher6.util.TextViewCustomFont;
import java.util.ArrayList;
import java.util.Collections;
import java.util.concurrent.atomic.AtomicReference;
import o4.CallableC1990a;
import o4.RunnableC1991b;
import t4.AbstractC2142f;

/* loaded from: classes.dex */
public class FavoriteContactWidget extends D3.d implements View.OnClickListener {

    /* renamed from: s1 */
    public static final /* synthetic */ int f18630s1 = 0;

    /* renamed from: b1 */
    public final Context f18631b1;

    /* renamed from: c1 */
    public final View f18632c1;

    /* renamed from: d1 */
    public final TextView f18633d1;

    /* renamed from: e1 */
    public final RecyclerView f18634e1;

    /* renamed from: f1 */
    public final TextViewCustomFont f18635f1;

    /* renamed from: g1 */
    public final C3.d f18636g1;
    public ArrayList h1;

    /* renamed from: i1 */
    public boolean f18637i1;
    public boolean j1;

    /* renamed from: k1 */
    public final Handler f18638k1;

    /* renamed from: l1 */
    public final com.google.android.gms.ads.internal.util.G f18639l1;
    public AtomicReference m1;

    /* renamed from: n1 */
    public final M3.a f18640n1;

    /* renamed from: o1 */
    public final int f18641o1;

    /* renamed from: p1 */
    public final boolean f18642p1;

    /* renamed from: q1 */
    public View.OnClickListener f18643q1;

    /* renamed from: r1 */
    public boolean f18644r1;

    public FavoriteContactWidget(Context context) {
        this(context, null);
    }

    public void getFavoriteContacts() {
        if (w3.j0.x(this.f18631b1)) {
            this.j1 = false;
            try {
                new CallableC1990a(new com.luutinhit.launcher6.appslibrary.k(1, this)).T(AbstractC2142f.f24195b).R(new RunnableC1991b(new f5.h(28, this), g4.b.a(), 0));
                return;
            } catch (NullPointerException e) {
                throw e;
            } catch (Throwable th) {
                throw Up.h(th, "subscribeActual failed", th);
            }
        }
        this.f18633d1.setVisibility(0);
        this.f18634e1.setVisibility(4);
    }

    @Override // D3.d
    public final void C0() {
        if (!q0()) {
            J0();
            L();
            L0();
            if (B()) {
                G();
            }
        }
    }

    @Override // D3.d
    public final void E0(float f6) {
        if (B()) {
            b0();
        }
    }

    public final void J0() {
        Launcher l2;
        if (Launcher.isUseLiquidGlass && !q0()) {
            setGlassEnabled(true);
            if (getBackdropManager() == null && (l2 = w3.j0.l(getContext())) != null && l2.getLiquidGlassBackdropManager() != null) {
                setBackdropManager(l2.getLiquidGlassBackdropManager());
                return;
            }
            return;
        }
        setGlassEnabled(false);
    }

    public final void K0() {
        boolean z5;
        ArrayList arrayList;
        int i6;
        int i7;
        boolean x2 = w3.j0.x(this.f18631b1);
        View findViewById = findViewById(R.id.favorite_contact_widget_content);
        View findViewById2 = findViewById(R.id.favorite_contact_widget_permission);
        if (findViewById2 != null && findViewById2.getVisibility() == 0) {
            z5 = true;
        } else {
            z5 = false;
        }
        if (findViewById != null) {
            if (x2) {
                i7 = 0;
            } else {
                i7 = 8;
            }
            findViewById.setVisibility(i7);
        }
        if (findViewById2 != null) {
            if (x2) {
                i6 = 8;
            } else {
                i6 = 0;
            }
            findViewById2.setVisibility(i6);
        }
        if (x2) {
            this.f18633d1.setVisibility(8);
            this.f18635f1.setVisibility(8);
            if (!q0() && !this.f18644r1) {
                try {
                    this.f18631b1.getContentResolver().registerContentObserver(ContactsContract.Contacts.CONTENT_STREQUENT_URI, true, this.f18640n1);
                    this.f18644r1 = true;
                } catch (Throwable th) {
                    th.getMessage();
                }
            }
            if (!this.j1 || (((arrayList = this.h1) != null && arrayList.size() <= 0) || z5)) {
                Handler handler = this.f18638k1;
                handler.removeCallbacksAndMessages(null);
                if (z5) {
                    getFavoriteContacts();
                    return;
                } else {
                    handler.postDelayed(this.f18639l1, 1000L);
                    return;
                }
            }
            return;
        }
        this.f18633d1.setVisibility(0);
        this.f18635f1.setVisibility(0);
    }

    /* JADX WARN: Removed duplicated region for block: B:35:0x00b4  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x00ff  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0065  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void L0() {
        int i6;
        int i7;
        int i8;
        float f6;
        C3.d dVar;
        float f7;
        float f8;
        int i9;
        int i10;
        boolean x2 = w3.j0.x(this.f18631b1);
        ConstraintLayoutRound constraintLayoutRound = (ConstraintLayoutRound) findViewById(R.id.favorite_contact_widget_content);
        LinearLayoutRound linearLayoutRound = (LinearLayoutRound) findViewById(R.id.favorite_contact_widget_permission);
        int i11 = this.f18641o1;
        boolean z5 = false;
        if (p0()) {
            i11 = 0;
            i6 = 0;
            i7 = 0;
            i8 = 0;
        } else {
            if (this.f18642p1) {
                i11 = getResources().getDimensionPixelSize(R.dimen.widget_margin_start_end);
                i6 = getResources().getDimensionPixelSize(R.dimen.widget_margin_top_bottom);
                int dimensionPixelSize = getResources().getDimensionPixelSize(R.dimen.widget_elevation_shadow);
                f6 = dimensionPixelSize;
                i8 = dimensionPixelSize;
                i7 = i11;
                boolean B5 = B();
                int i12 = R.drawable.round_rect_widget_white;
                int i13 = 8;
                if (constraintLayoutRound != null) {
                    FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) constraintLayoutRound.getLayoutParams();
                    if (layoutParams.leftMargin != i11 || layoutParams.topMargin != i6 || layoutParams.rightMargin != i7 || layoutParams.bottomMargin != i8) {
                        layoutParams.setMargins(i11, i6, i7, i8);
                        constraintLayoutRound.setLayoutParams(layoutParams);
                    }
                    if (x2 && !B5) {
                        f8 = f6;
                    } else {
                        f8 = 0.0f;
                    }
                    if (constraintLayoutRound.getElevation() != f8) {
                        constraintLayoutRound.setElevation(f8);
                    }
                    if (x2) {
                        i9 = 0;
                    } else {
                        i9 = 8;
                    }
                    constraintLayoutRound.setVisibility(i9);
                    if (B5) {
                        constraintLayoutRound.setBackgroundResource(0);
                    } else {
                        if (o0()) {
                            i10 = R.drawable.round_rect_qsb_dark;
                        } else {
                            i10 = R.drawable.round_rect_widget_white;
                        }
                        constraintLayoutRound.setBackgroundResource(i10);
                    }
                }
                if (linearLayoutRound != null) {
                    FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) linearLayoutRound.getLayoutParams();
                    if (layoutParams2.leftMargin != i11 || layoutParams2.topMargin != i6 || layoutParams2.rightMargin != i7 || layoutParams2.bottomMargin != i8) {
                        layoutParams2.setMargins(i11, i6, i7, i8);
                        linearLayoutRound.setLayoutParams(layoutParams2);
                    }
                    if (!x2 && !B5) {
                        f7 = f6;
                    } else {
                        f7 = 0.0f;
                    }
                    if (linearLayoutRound.getElevation() != f7) {
                        linearLayoutRound.setElevation(f7);
                    }
                    if (!x2) {
                        i13 = 0;
                    }
                    linearLayoutRound.setVisibility(i13);
                    if (B5) {
                        linearLayoutRound.setBackgroundResource(0);
                    } else {
                        if (o0()) {
                            i12 = R.drawable.round_rect_qsb_dark;
                        }
                        linearLayoutRound.setBackgroundResource(i12);
                    }
                }
                dVar = this.f18636g1;
                if (dVar != null) {
                    if (B5 || o0()) {
                        z5 = true;
                    }
                    dVar.f753t = z5;
                    dVar.f();
                }
                A0(i11, i6, i7);
            }
            i6 = i11;
            i7 = i6;
            i8 = i7;
        }
        f6 = 0.0f;
        boolean B52 = B();
        int i122 = R.drawable.round_rect_widget_white;
        int i132 = 8;
        if (constraintLayoutRound != null) {
        }
        if (linearLayoutRound != null) {
        }
        dVar = this.f18636g1;
        if (dVar != null) {
        }
        A0(i11, i6, i7);
    }

    @Override // D3.d, com.luutinhit.launcher6.core.LiquidGlassView
    public int getGlassHeight() {
        View findViewById = findViewById(R.id.favorite_contact_widget_content);
        if (findViewById != null && findViewById.getHeight() > 0) {
            return findViewById.getHeight();
        }
        return super.getGlassHeight();
    }

    @Override // D3.d, com.luutinhit.launcher6.core.LiquidGlassView
    public float getGlassLeft() {
        if (findViewById(R.id.favorite_contact_widget_content) != null) {
            return r0.getLeft();
        }
        return 0.0f;
    }

    @Override // D3.d, com.luutinhit.launcher6.core.LiquidGlassView
    public float getGlassTop() {
        if (findViewById(R.id.favorite_contact_widget_content) != null) {
            return r0.getTop();
        }
        return 0.0f;
    }

    @Override // D3.d, com.luutinhit.launcher6.core.LiquidGlassView
    public int getGlassWidth() {
        View findViewById = findViewById(R.id.favorite_contact_widget_content);
        if (findViewById != null && findViewById.getWidth() > 0) {
            return findViewById.getWidth();
        }
        return super.getGlassWidth();
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [h4.b, java.util.concurrent.atomic.AtomicReference] */
    @Override // D3.y
    public final void i0() {
        ?? r02 = this.m1;
        if (r02 != 0) {
            r02.b();
        }
    }

    @Override // D3.y
    public final void j0(boolean z5) {
        boolean z6;
        boolean z7;
        View findViewById = findViewById(R.id.favorite_contact_widget_permission);
        boolean z8 = false;
        if (findViewById != null && findViewById.getVisibility() == 0) {
            z6 = true;
        } else {
            z6 = false;
        }
        boolean x2 = w3.j0.x(this.f18631b1);
        if (z6 && x2) {
            z8 = true;
        }
        if (!z5 && !z8) {
            if (B()) {
                b0();
                return;
            }
            return;
        }
        if (this.f18637i1 != o0() || z8) {
            boolean o02 = o0();
            this.f18637i1 = o02;
            L0();
            C3.d dVar = this.f18636g1;
            if (dVar != null) {
                if (!B() && !o02) {
                    z7 = false;
                } else {
                    z7 = true;
                }
                dVar.f753t = z7;
                dVar.f();
            }
        }
        if (z8 || (x2 && !this.j1)) {
            if (B()) {
                G();
            }
            K0();
        }
        if (B()) {
            b0();
        }
    }

    @Override // D3.d, com.luutinhit.launcher6.core.LiquidGlassView, android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        J0();
        F0();
        L0();
        K0();
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        boolean shouldShowRequestPermissionRationale;
        if (view.getId() == R.id.button_request_contact_permission) {
            Context context = this.f18631b1;
            if (context instanceof Launcher) {
                Launcher launcher = (Launcher) context;
                if (f3.f18255h) {
                    shouldShowRequestPermissionRationale = launcher.shouldShowRequestPermissionRationale("android.permission.READ_CONTACTS");
                    if (shouldShowRequestPermissionRationale) {
                        android.support.v4.media.session.i.E(launcher, new String[]{"android.permission.READ_CONTACTS"}, 68);
                        return;
                    } else {
                        w3.j0.E(launcher, "android.permission.READ_CONTACTS");
                        return;
                    }
                }
                return;
            }
            return;
        }
        if (q0()) {
            View.OnClickListener onClickListener = this.f18643q1;
            if (onClickListener != null && onClickListener != this) {
                onClickListener.onClick(this);
                return;
            }
            return;
        }
        Launcher l2 = w3.j0.l(getContext());
        if (l2 != null && !l2.isShaking()) {
            try {
                Intent intent = new Intent("android.intent.action.VIEW", ContactsContract.Contacts.CONTENT_URI);
                intent.addFlags(268435456);
                this.f18631b1.startActivity(intent);
            } catch (Exception e) {
                e.getMessage();
            }
        }
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [h4.b, java.util.concurrent.atomic.AtomicReference] */
    /* JADX WARN: Type inference failed for: r0v9, types: [h4.b, java.util.concurrent.atomic.AtomicReference] */
    @Override // D3.d, com.luutinhit.launcher6.core.LiquidGlassView, android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        this.f18638k1.removeCallbacksAndMessages(null);
        ?? r02 = this.m1;
        if (r02 != 0 && !r02.e()) {
            this.m1.b();
        }
        this.m1 = null;
        setBackdropManager(null);
        super.onDetachedFromWindow();
        if (this.f18644r1) {
            try {
                this.f18631b1.getContentResolver().unregisterContentObserver(this.f18640n1);
            } catch (Throwable unused) {
            }
            this.f18644r1 = false;
        }
        if (q0()) {
            ArrayList arrayList = this.h1;
            if (arrayList != null) {
                arrayList.clear();
            }
            C3.d dVar = this.f18636g1;
            if (dVar != null) {
                dVar.f750q = Collections.EMPTY_LIST;
                dVar.f();
            }
            this.j1 = false;
        }
    }

    @Override // com.luutinhit.launcher6.core.LiquidGlassView, android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z5, int i6, int i7, int i8, int i9) {
        super.onLayout(z5, i6, i7, i8, i9);
        if (B()) {
            b0();
            return;
        }
        if (Launcher.isUseLiquidGlass && !q0()) {
            J0();
            if (B()) {
                b0();
            }
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i6, int i7) {
        if (p0() || q0()) {
            int size = View.MeasureSpec.getSize(i7);
            int size2 = View.MeasureSpec.getSize(i6);
            if (size2 > 0 && size > 0) {
                super.onMeasure(View.MeasureSpec.makeMeasureSpec(size2, 1073741824), View.MeasureSpec.makeMeasureSpec(size, 1073741824));
                return;
            }
        }
        int size3 = View.MeasureSpec.getSize(i6);
        if (size3 <= 0) {
            Launcher launcher = this.f897P0;
            if (launcher != null && launcher.getDeviceProfile() != null) {
                size3 = this.f897P0.getDeviceProfile().f17819n;
            }
            if (size3 <= 0) {
                size3 = getResources().getDisplayMetrics().widthPixels;
            }
        }
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(size3, 1073741824), View.MeasureSpec.makeMeasureSpec(size3 / 2, 1073741824));
    }

    @Override // android.view.View
    public final void onWindowVisibilityChanged(int i6) {
        View findViewById;
        super.onWindowVisibilityChanged(i6);
        if (i6 == 0 && isAttachedToWindow() && !q0() && (findViewById = findViewById(R.id.favorite_contact_widget_permission)) != null && findViewById.getVisibility() == 0 && w3.j0.x(this.f18631b1)) {
            L0();
            if (B()) {
                G();
            }
            K0();
        }
    }

    @Override // android.view.View
    public void setOnClickListener(View.OnClickListener onClickListener) {
        if (onClickListener != this) {
            this.f18643q1 = onClickListener;
        }
        super.setOnClickListener(this);
    }

    public FavoriteContactWidget(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public FavoriteContactWidget(Context context, AttributeSet attributeSet, int i6) {
        super(context, attributeSet, i6);
        this.h1 = new ArrayList();
        this.j1 = false;
        this.f18638k1 = new Handler();
        this.f18639l1 = new com.google.android.gms.ads.internal.util.G(1, this);
        this.f18640n1 = new M3.a(this, new Handler(), 3);
        this.f18642p1 = false;
        this.f18644r1 = false;
        if (attributeSet != null) {
            TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, com.luutinhit.launcherios.g.f20313l);
            this.f18642p1 = obtainStyledAttributes.getBoolean(0, false);
            obtainStyledAttributes.recycle();
        }
        this.f18631b1 = context;
        this.f18637i1 = o0();
        this.f18641o1 = getDefaultWidgetPadding();
        this.j1 = false;
        View inflate = LayoutInflater.from(this.f18631b1).inflate(R.layout.favorite_contact_widget, (ViewGroup) this, true);
        this.f18632c1 = inflate;
        RecyclerView recyclerView = (RecyclerView) inflate.findViewById(R.id.favourite_contracts_one);
        this.f18634e1 = recyclerView;
        recyclerView.setFocusableInTouchMode(false);
        this.f18633d1 = (TextView) this.f18632c1.findViewById(R.id.contact_error);
        TextViewCustomFont textViewCustomFont = (TextViewCustomFont) this.f18632c1.findViewById(R.id.button_request_contact_permission);
        this.f18635f1 = textViewCustomFont;
        textViewCustomFont.setOnClickListener(this);
        this.f18634e1.setItemAnimator(null);
        RecyclerView recyclerView2 = this.f18634e1;
        Context context2 = this.f18631b1;
        boolean o02 = o0();
        C3.d dVar = new C3.d();
        dVar.f750q = new ArrayList();
        dVar.f751r = -1;
        dVar.f748o = context2;
        dVar.f749p = LayoutInflater.from(context2);
        dVar.f752s = AnimationUtils.loadAnimation(context2, android.R.anim.fade_in);
        dVar.f753t = o02;
        this.f18636g1 = dVar;
        recyclerView2.setAdapter(dVar);
        this.f18634e1.setLayoutManager(new GridLayoutManager(4, 0));
        setOnClickListener(this);
    }
}
