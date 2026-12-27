package Z;

import android.widget.EditText;
import androidx.appcompat.widget.SwitchCompat;
import java.lang.ref.WeakReference;

/* loaded from: classes.dex */
public final class h extends androidx.emoji2.text.f {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f4161a = 0;

    /* renamed from: b, reason: collision with root package name */
    public final WeakReference f4162b;

    public h(EditText editText) {
        this.f4162b = new WeakReference(editText);
    }

    @Override // androidx.emoji2.text.f
    public void a() {
        switch (this.f4161a) {
            case 1:
                SwitchCompat switchCompat = (SwitchCompat) this.f4162b.get();
                if (switchCompat != null) {
                    switchCompat.c();
                    return;
                }
                return;
            default:
                return;
        }
    }

    @Override // androidx.emoji2.text.f
    public final void b() {
        switch (this.f4161a) {
            case 0:
                i.a((EditText) this.f4162b.get(), 1);
                return;
            default:
                SwitchCompat switchCompat = (SwitchCompat) this.f4162b.get();
                if (switchCompat != null) {
                    switchCompat.c();
                    return;
                }
                return;
        }
    }

    public h(SwitchCompat switchCompat) {
        this.f4162b = new WeakReference(switchCompat);
    }
}
