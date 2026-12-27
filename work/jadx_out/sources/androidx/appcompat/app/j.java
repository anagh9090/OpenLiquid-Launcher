package androidx.appcompat.app;

import android.os.Bundle;
import android.view.LayoutInflater;
import androidx.fragment.app.FragmentActivity;
import com.google.android.gms.ads.internal.util.D;
import d.InterfaceC1697a;

/* loaded from: classes.dex */
public final class j implements InterfaceC1697a {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f4918a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ FragmentActivity f4919b;

    public /* synthetic */ j(FragmentActivity fragmentActivity, int i6) {
        this.f4918a = i6;
        this.f4919b = fragmentActivity;
    }

    @Override // d.InterfaceC1697a
    public final void a() {
        switch (this.f4918a) {
            case 0:
                AppCompatActivity appCompatActivity = (AppCompatActivity) this.f4919b;
                l D5 = appCompatActivity.D();
                u uVar = (u) D5;
                LayoutInflater from = LayoutInflater.from(uVar.f4986n);
                if (from.getFactory() == null) {
                    from.setFactory2(uVar);
                } else {
                    boolean z5 = from.getFactory2() instanceof u;
                }
                ((D) appCompatActivity.f4780o.f6886l).c("androidx:appcompat");
                D5.c();
                return;
            default:
                FragmentActivity fragmentActivity = this.f4919b;
                androidx.fragment.app.p pVar = (androidx.fragment.app.p) fragmentActivity.f6049A.f21401l;
                pVar.f6216n.b(pVar, pVar, null);
                Bundle c6 = ((D) fragmentActivity.f4780o.f6886l).c("android:support:fragments");
                if (c6 != null) {
                    ((androidx.fragment.app.p) fragmentActivity.f6049A.f21401l).f6216n.K(c6.getParcelable("android:support:fragments"));
                    return;
                }
                return;
        }
    }
}
