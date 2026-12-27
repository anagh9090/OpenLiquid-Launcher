package I3;

import android.app.Activity;
import android.app.DatePickerDialog;
import android.content.Context;
import android.view.View;
import android.widget.DatePicker;
import android.widget.Toast;
import androidx.appcompat.widget.AppCompatEditText;
import com.google.android.renderscript.R;
import com.luutinhit.launcher6.leftpage.widgets.RunnableC1618v;
import com.luutinhit.launcher6.leftpage.widgets.RunnableC1622z;
import com.luutinhit.launcherios.activity.IconChangeActivity;
import com.luutinhit.launcherios.activity.ProtectAppsActivity;

/* loaded from: classes.dex */
public final /* synthetic */ class q implements View.OnClickListener {

    /* renamed from: k, reason: collision with root package name */
    public final /* synthetic */ int f1733k;

    /* renamed from: l, reason: collision with root package name */
    public final /* synthetic */ Object f1734l;

    /* renamed from: m, reason: collision with root package name */
    public final /* synthetic */ Object f1735m;

    /* renamed from: n, reason: collision with root package name */
    public final /* synthetic */ Object f1736n;

    public /* synthetic */ q(IconChangeActivity iconChangeActivity, androidx.appcompat.app.h hVar, String str) {
        this.f1733k = 5;
        this.f1734l = iconChangeActivity;
        this.f1736n = hVar;
        this.f1735m = str;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        Object obj = this.f1736n;
        Object obj2 = this.f1735m;
        Object obj3 = this.f1734l;
        switch (this.f1733k) {
            case 0:
                Context context = (Context) obj2;
                com.bumptech.glide.d.y((AppCompatEditText) obj3);
                try {
                    Toast.makeText(context, R.string.rating_dialog_thank_you, 0).show();
                } catch (Throwable unused) {
                }
                com.bumptech.glide.d.N((androidx.appcompat.app.h) obj);
                return;
            case 1:
                ((String[]) obj3)[0] = (String) obj2;
                ((RunnableC1622z) obj).run();
                return;
            case 2:
                final int[] iArr = (int[]) obj2;
                final D3.n nVar = (D3.n) obj;
                new DatePickerDialog((Activity) obj3, new DatePickerDialog.OnDateSetListener() { // from class: com.luutinhit.launcher6.leftpage.widgets.u
                    @Override // android.app.DatePickerDialog.OnDateSetListener
                    public final void onDateSet(DatePicker datePicker, int i6, int i7, int i8) {
                        int[] iArr2 = iArr;
                        iArr2[0] = i6;
                        iArr2[1] = i7;
                        iArr2[2] = i8;
                        nVar.run();
                    }
                }, iArr[0], iArr[1], iArr[2]).show();
                return;
            case 3:
                ((String[]) obj3)[0] = (String) obj2;
                ((RunnableC1618v) obj).run();
                return;
            case 4:
                ((String[]) obj3)[0] = (String) obj2;
                ((RunnableC1622z) obj).run();
                return;
            case 5:
                int i6 = IconChangeActivity.f19777W;
                IconChangeActivity iconChangeActivity = (IconChangeActivity) obj3;
                iconChangeActivity.getClass();
                ((androidx.appcompat.app.h) obj).dismiss();
                String str = (String) obj2;
                iconChangeActivity.f19786S = str;
                iconChangeActivity.M(str);
                return;
            default:
                int i7 = ProtectAppsActivity.f19895e0;
                AppCompatEditText appCompatEditText = (AppCompatEditText) obj3;
                if (appCompatEditText == null) {
                    appCompatEditText = (AppCompatEditText) obj2;
                }
                com.bumptech.glide.d.y(appCompatEditText);
                ((androidx.appcompat.app.h) obj).dismiss();
                return;
        }
    }

    public /* synthetic */ q(Object obj, Object obj2, Object obj3, int i6) {
        this.f1733k = i6;
        this.f1734l = obj;
        this.f1735m = obj2;
        this.f1736n = obj3;
    }
}
