package A3;

import android.view.View;

/* loaded from: classes.dex */
public final class b implements View.OnClickListener {

    /* renamed from: k, reason: collision with root package name */
    public final /* synthetic */ f f96k;

    public b(f fVar) {
        this.f96k = fVar;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        e eVar;
        f fVar = this.f96k;
        if (fVar.isEnabled() && fVar.h()) {
            e eVar2 = fVar.f107B;
            e eVar3 = e.f99k;
            if (eVar2 != eVar3 && eVar2 != (eVar = e.f101m)) {
                if (fVar.f111F < 1.0f) {
                    fVar.setPanelState(eVar);
                    return;
                } else {
                    fVar.setPanelState(eVar3);
                    return;
                }
            }
            fVar.setPanelState(e.f100l);
        }
    }
}
