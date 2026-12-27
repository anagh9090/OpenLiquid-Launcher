package E3;

import android.content.Intent;
import android.view.View;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatImageView;
import com.google.android.renderscript.R;
import com.luutinhit.launcherios.activity.C1693p;
import com.luutinhit.launcherios.activity.C1694q;
import com.luutinhit.launcherios.activity.IconChangeActivity;
import h4.C1794a;
import m4.C1964a;
import o4.RunnableC1991b;
import p4.C2018a;
import p4.C2019b;
import r0.e0;
import t4.AbstractC2142f;

/* loaded from: classes.dex */
public final class d extends e0 implements View.OnClickListener {

    /* renamed from: E, reason: collision with root package name */
    public final TextView f1105E;

    /* renamed from: F, reason: collision with root package name */
    public final AppCompatImageView f1106F;

    /* renamed from: G, reason: collision with root package name */
    public final AppCompatImageView f1107G;

    /* renamed from: H, reason: collision with root package name */
    public final AppCompatImageView f1108H;

    /* renamed from: I, reason: collision with root package name */
    public final View f1109I;

    /* renamed from: J, reason: collision with root package name */
    public Boolean f1110J;

    /* renamed from: K, reason: collision with root package name */
    public final /* synthetic */ e f1111K;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d(e eVar, View view) {
        super(view);
        this.f1111K = eVar;
        this.f1105E = (TextView) view.findViewById(R.id.label);
        this.f1106F = (AppCompatImageView) view.findViewById(R.id.icon_app);
        AppCompatImageView appCompatImageView = (AppCompatImageView) view.findViewById(R.id.edit);
        this.f1107G = appCompatImageView;
        AppCompatImageView appCompatImageView2 = (AppCompatImageView) view.findViewById(R.id.reload);
        this.f1108H = appCompatImageView2;
        this.f1109I = view.findViewById(R.id.view);
        appCompatImageView.setOnClickListener(this);
        appCompatImageView2.setOnClickListener(this);
    }

    public static void F(d dVar, boolean z5) {
        Boolean bool = dVar.f1110J;
        if (bool != null && bool.booleanValue() == z5) {
            return;
        }
        e eVar = dVar.f1111K;
        dVar.f23681k.setBackgroundResource(eVar.f1117s);
        dVar.f1105E.setTextColor(eVar.f1118t);
        android.support.v4.media.session.i.H(dVar.f1107G, eVar.f1120v);
        android.support.v4.media.session.i.H(dVar.f1108H, eVar.f1120v);
        View view = dVar.f1109I;
        if (view != null) {
            view.setBackgroundColor(eVar.f1119u);
        }
        dVar.f1110J = Boolean.valueOf(z5);
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        int h6;
        e eVar = this.f1111K;
        if (eVar.f1113o != null && eVar.f1112n != null && (h6 = h()) != -1 && h6 < eVar.f1112n.size()) {
            J3.a aVar = (J3.a) eVar.f1112n.get(h6);
            IconChangeActivity iconChangeActivity = eVar.f1113o;
            AppCompatImageView appCompatImageView = this.f1106F;
            int i6 = aVar.f1793a;
            iconChangeActivity.getClass();
            if (view != null) {
                try {
                    int id = view.getId();
                    String str = aVar.f1796d;
                    if (id == R.id.edit) {
                        if (str != null) {
                            iconChangeActivity.L(appCompatImageView, str, h6);
                            return;
                        }
                        return;
                    }
                    if (id == R.id.reload && str != null) {
                        Intent intent = new Intent("com.luutinhit.launcherios.ACTION_RELOAD_ICON");
                        intent.putExtra("EXTRA_COMPONENT_NAME", str);
                        intent.putExtra("EXTRA_ICON_ID", -1);
                        intent.setPackage(iconChangeActivity.getPackageName());
                        iconChangeActivity.sendBroadcast(intent);
                        C1794a c1794a = iconChangeActivity.f19788U;
                        C2019b P5 = new C2018a(new B3.m(3, iconChangeActivity, str)).P(AbstractC2142f.f24195b);
                        g4.e a6 = g4.b.a();
                        C1964a c1964a = new C1964a(new C1693p(iconChangeActivity, h6, 1), new C1694q(iconChangeActivity, 3), 1);
                        try {
                            P5.N(new RunnableC1991b(c1964a, a6, 1));
                            c1794a.a(c1964a);
                        } catch (NullPointerException e) {
                            throw e;
                        } catch (Throwable th) {
                            com.bumptech.glide.d.h0(th);
                            NullPointerException nullPointerException = new NullPointerException("subscribeActual failed");
                            nullPointerException.initCause(th);
                            throw nullPointerException;
                        }
                    }
                } catch (Throwable th2) {
                    th2.getMessage();
                }
            }
        }
    }
}
