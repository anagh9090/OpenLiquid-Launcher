package B0;

import android.view.View;

/* loaded from: classes.dex */
public final class h extends p {

    /* renamed from: k, reason: collision with root package name */
    public final /* synthetic */ int f233k;

    /* renamed from: l, reason: collision with root package name */
    public Object f234l;

    public /* synthetic */ h() {
        this.f233k = 2;
    }

    @Override // B0.p, B0.n
    public void a(o oVar) {
        switch (this.f233k) {
            case 2:
                C0000a c0000a = (C0000a) this.f234l;
                if (!c0000a.f215J) {
                    c0000a.I();
                    c0000a.f215J = true;
                    return;
                }
                return;
            default:
                return;
        }
    }

    @Override // B0.n
    public final void c(o oVar) {
        switch (this.f233k) {
            case 0:
                x xVar = w.f284a;
                xVar.b0((View) this.f234l, 1.0f);
                xVar.getClass();
                oVar.z(this);
                return;
            case 1:
                ((o) this.f234l).B();
                oVar.z(this);
                return;
            default:
                C0000a c0000a = (C0000a) this.f234l;
                int i6 = c0000a.f214I - 1;
                c0000a.f214I = i6;
                if (i6 == 0) {
                    c0000a.f215J = false;
                    c0000a.q();
                }
                oVar.z(this);
                return;
        }
    }

    public /* synthetic */ h(int i6, Object obj) {
        this.f233k = i6;
        this.f234l = obj;
    }
}
