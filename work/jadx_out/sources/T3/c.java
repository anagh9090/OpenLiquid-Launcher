package T3;

import android.view.View;

/* loaded from: classes.dex */
public final class c implements View.OnClickListener {

    /* renamed from: k, reason: collision with root package name */
    public final /* synthetic */ d f3303k;

    public c(d dVar) {
        this.f3303k = dVar;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        this.f3303k.M().onBackPressed();
    }
}
