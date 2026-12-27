package T3;

import android.util.TypedValue;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.F;
import androidx.fragment.app.o;
import com.google.android.renderscript.R;
import com.luutinhit.wallpaper.livewallpaper.MyViewPager;
import f5.j;
import org.greenrobot.eventbus.ThreadMode;

/* loaded from: classes.dex */
public class i extends o {

    /* renamed from: c0, reason: collision with root package name */
    public MyViewPager f3311c0;

    @Override // androidx.fragment.app.o
    public final void E() {
        this.f6183N = true;
        f5.d.b().i(this);
    }

    @Override // androidx.fragment.app.o
    public final void F() {
        this.f6183N = true;
        f5.d.b().k(this);
    }

    @j(threadMode = ThreadMode.MAIN)
    public void onMessageEvent(com.luutinhit.wallpaper.livewallpaper.b bVar) {
        throw null;
    }

    @Override // androidx.fragment.app.o
    public final View x(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        this.f3311c0 = (MyViewPager) layoutInflater.inflate(R.layout.fragment_main, viewGroup, false);
        this.f3311c0.setAdapter(new F(l()));
        TypedValue.applyDimension(1, 16.0f, p().getDisplayMetrics());
        return this.f3311c0;
    }
}
