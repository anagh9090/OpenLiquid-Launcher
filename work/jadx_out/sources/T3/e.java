package T3;

import I2.C0057a;
import I2.InterfaceC0063g;
import android.widget.CompoundButton;
import com.google.android.material.chip.Chip;

/* loaded from: classes.dex */
public final class e implements CompoundButton.OnCheckedChangeListener {

    /* renamed from: k, reason: collision with root package name */
    public final /* synthetic */ int f3304k;

    /* renamed from: l, reason: collision with root package name */
    public final /* synthetic */ Object f3305l;

    public /* synthetic */ e(int i6, Object obj) {
        this.f3304k = i6;
        this.f3305l = obj;
    }

    @Override // android.widget.CompoundButton.OnCheckedChangeListener
    public final void onCheckedChanged(CompoundButton compoundButton, boolean z5) {
        switch (this.f3304k) {
            case 0:
                g gVar = (g) this.f3305l;
                gVar.f3309d0.putBoolean("power_saver", z5);
                gVar.f3309d0.apply();
                return;
            case 1:
                g gVar2 = (g) this.f3305l;
                gVar2.f3309d0.putBoolean("scroll", z5);
                gVar2.f3309d0.apply();
                return;
            default:
                Chip chip = (Chip) this.f3305l;
                InterfaceC0063g interfaceC0063g = chip.f16148t;
                if (interfaceC0063g != null) {
                    f5.h hVar = (f5.h) interfaceC0063g;
                    hVar.getClass();
                    C0057a c0057a = (C0057a) hVar.f21401l;
                    if (!z5 ? c0057a.e(chip, c0057a.f1558l) : c0057a.a(chip)) {
                        c0057a.d();
                    }
                }
                CompoundButton.OnCheckedChangeListener onCheckedChangeListener = chip.f16147s;
                if (onCheckedChangeListener != null) {
                    onCheckedChangeListener.onCheckedChanged(compoundButton, z5);
                    return;
                }
                return;
        }
    }
}
