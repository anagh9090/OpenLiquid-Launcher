package i3;

import android.view.View;

/* renamed from: i3.g, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class ViewOnClickListenerC1833g implements View.OnClickListener {

    /* renamed from: k, reason: collision with root package name */
    public final /* synthetic */ C1834h f21851k;

    public ViewOnClickListenerC1833g(C1834h c1834h) {
        this.f21851k = c1834h;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        C1834h c1834h = this.f21851k;
        M3.i iVar = c1834h.f21854G.f21857p;
        if (iVar != null) {
            iVar.r(c1834h.f21853F);
        }
    }
}
