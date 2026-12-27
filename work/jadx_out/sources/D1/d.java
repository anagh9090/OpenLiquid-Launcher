package D1;

import android.view.View;

/* loaded from: classes.dex */
public final class d implements View.OnClickListener {

    /* renamed from: k, reason: collision with root package name */
    public final /* synthetic */ b f857k;

    public d(b bVar) {
        this.f857k = bVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        b bVar = this.f857k;
        bVar.f830G = 2;
        bVar.f832l.finish();
    }
}
