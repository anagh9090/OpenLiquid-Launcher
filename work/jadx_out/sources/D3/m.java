package D3;

import android.graphics.Typeface;
import android.view.View;
import android.widget.AdapterView;
import androidx.appcompat.widget.SearchView;
import com.google.android.renderscript.R;
import com.luutinhit.launcher6.leftpage.widgets.AnalogClockWidget_2x2;
import com.luutinhit.launcher6.leftpage.widgets.DigitalClockWidget_2x2;
import com.luutinhit.launcher6.widget.view.AnalogClockView;
import com.luutinhit.launcher6.widget.view.DigitalClockView;
import java.util.ArrayList;
import java.util.TimeZone;
import m.C1909d0;
import m.C1923k0;

/* loaded from: classes.dex */
public final class m implements AdapterView.OnItemSelectedListener {

    /* renamed from: k, reason: collision with root package name */
    public final /* synthetic */ int f928k;

    /* renamed from: l, reason: collision with root package name */
    public final /* synthetic */ Object f929l;

    public /* synthetic */ m(int i6, Object obj) {
        this.f928k = i6;
        this.f929l = obj;
    }

    @Override // android.widget.AdapterView.OnItemSelectedListener
    public final void onItemSelected(AdapterView adapterView, View view, int i6, long j6) {
        String str;
        String str2;
        C1909d0 c1909d0;
        Object obj = this.f929l;
        switch (this.f928k) {
            case 0:
                s sVar = (s) obj;
                if (!sVar.f986c0 && i6 >= 0) {
                    ArrayList arrayList = sVar.f983W;
                    if (i6 < arrayList.size()) {
                        q qVar = (q) arrayList.get(i6);
                        String string = sVar.getResources().getString(R.string.digital_clock_default_city_code);
                        if (string.equalsIgnoreCase(qVar.f945a)) {
                            str = TimeZone.getDefault().getID();
                        } else {
                            str = qVar.f947c;
                        }
                        String str3 = qVar.f945a;
                        if (string.equalsIgnoreCase(str3)) {
                            T1.j jVar = DigitalClockView.f19513p0;
                            str2 = T1.j.m(str);
                        } else {
                            str2 = str3;
                        }
                        DigitalClockWidget_2x2 digitalClockWidget_2x2 = sVar.f1010x;
                        if (digitalClockWidget_2x2 != null && digitalClockWidget_2x2.getClockView() != null) {
                            sVar.f1010x.getClockView().setCityCode(str2);
                            sVar.f1010x.getClockView().setTimeZoneId(str);
                        }
                        AnalogClockWidget_2x2 analogClockWidget_2x2 = sVar.f1011y;
                        if (analogClockWidget_2x2 != null && analogClockWidget_2x2.getClockView() != null) {
                            if (string.equalsIgnoreCase(str3)) {
                                Typeface typeface = AnalogClockView.f19426Q0;
                                str3 = com.bumptech.glide.d.q(str);
                            }
                            sVar.f1011y.getClockView().setCityCode(str3);
                            sVar.f1011y.getClockView().setTimeZoneId(str);
                            return;
                        }
                        return;
                    }
                    return;
                }
                return;
            case 1:
                if (i6 != -1 && (c1909d0 = ((C1923k0) obj).f22567m) != null) {
                    c1909d0.setListSelectionHidden(false);
                    return;
                }
                return;
            default:
                ((SearchView) obj).q(i6);
                return;
        }
    }

    @Override // android.widget.AdapterView.OnItemSelectedListener
    public final void onNothingSelected(AdapterView adapterView) {
        int i6 = this.f928k;
    }

    private final void a(AdapterView adapterView) {
    }

    private final void b(AdapterView adapterView) {
    }

    private final void c(AdapterView adapterView) {
    }
}
