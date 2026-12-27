package G2;

import O.Y;
import android.view.View;
import androidx.appcompat.widget.ActionBarContextView;
import com.google.android.material.floatingactionbutton.FloatingActionButton;

/* loaded from: classes.dex */
public final class b implements Y {

    /* renamed from: k, reason: collision with root package name */
    public boolean f1278k;

    /* renamed from: l, reason: collision with root package name */
    public int f1279l;

    /* renamed from: m, reason: collision with root package name */
    public final View f1280m;

    public b(FloatingActionButton floatingActionButton) {
        this.f1278k = false;
        this.f1279l = 0;
        this.f1280m = floatingActionButton;
    }

    @Override // O.Y
    public void a() {
        if (this.f1278k) {
            return;
        }
        ActionBarContextView actionBarContextView = (ActionBarContextView) this.f1280m;
        actionBarContextView.f5064p = null;
        ActionBarContextView.b(actionBarContextView, this.f1279l);
    }

    @Override // O.Y
    public void b() {
        this.f1278k = true;
    }

    @Override // O.Y
    public void c() {
        ActionBarContextView.a((ActionBarContextView) this.f1280m);
        this.f1278k = false;
    }

    public b(ActionBarContextView actionBarContextView) {
        this.f1280m = actionBarContextView;
        this.f1278k = false;
    }
}
