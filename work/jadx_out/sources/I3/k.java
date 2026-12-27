package I3;

import android.view.View;

/* loaded from: classes.dex */
public final /* synthetic */ class k implements View.OnClickListener {

    /* renamed from: k, reason: collision with root package name */
    public final /* synthetic */ int f1708k;

    /* renamed from: l, reason: collision with root package name */
    public final /* synthetic */ androidx.appcompat.app.h f1709l;

    public /* synthetic */ k(androidx.appcompat.app.h hVar, int i6) {
        this.f1708k = i6;
        this.f1709l = hVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        switch (this.f1708k) {
            case 0:
                this.f1709l.dismiss();
                return;
            case 1:
                this.f1709l.dismiss();
                return;
            default:
                com.bumptech.glide.d.N(this.f1709l);
                return;
        }
    }
}
