package T3;

import S2.l;
import android.content.Intent;
import android.content.SharedPreferences;
import android.net.Uri;
import android.text.Html;
import android.text.SpannableString;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.CheckBox;
import android.widget.SeekBar;
import android.widget.TextView;
import android.widget.Toast;
import androidx.fragment.app.o;
import com.google.android.material.tabs.TabLayout;
import com.google.android.renderscript.R;
import f5.j;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayList;
import org.greenrobot.eventbus.ThreadMode;

/* loaded from: classes.dex */
public class g extends o {

    /* renamed from: c0, reason: collision with root package name */
    public int f3308c0 = 0;

    /* renamed from: d0, reason: collision with root package name */
    public SharedPreferences.Editor f3309d0;

    /* renamed from: e0, reason: collision with root package name */
    public TabLayout f3310e0;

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
    public final void r(int i6, int i7, Intent intent) {
        S2.h g;
        super.r(i6, i7, intent);
        if (i6 == 0) {
            if (i7 == -1 && intent != null) {
                Uri data = intent.getData();
                InputStream inputStream = null;
                if (data != null) {
                    try {
                        inputStream = d().getContentResolver().openInputStream(data);
                    } catch (Exception e) {
                        e.printStackTrace();
                    }
                }
                if (inputStream != null) {
                    try {
                        FileOutputStream openFileOutput = d().openFileOutput("custom_wallpaper", 0);
                        byte[] bArr = new byte[1024];
                        while (true) {
                            int read = inputStream.read(bArr);
                            if (read > 0) {
                                openFileOutput.write(bArr, 0, read);
                            } else {
                                inputStream.close();
                                openFileOutput.flush();
                                openFileOutput.close();
                                int i8 = (this.f3308c0 % 2) + 1;
                                this.f3308c0 = i8;
                                this.f3309d0.putInt("default_picture", i8);
                                this.f3309d0.apply();
                                return;
                            }
                        }
                    } catch (IOException e4) {
                        e4.printStackTrace();
                        Toast.makeText(d(), R.string.toast_failed_set_picture, 1).show();
                    }
                } else {
                    Toast.makeText(d(), R.string.toast_invalid_pic_path, 1).show();
                }
            }
            if (this.f3308c0 == 0 && (g = this.f3310e0.g(0)) != null) {
                g.a();
            }
        }
    }

    @Override // androidx.fragment.app.o
    public final View x(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        int i6 = 0;
        View inflate = layoutInflater.inflate(R.layout.fragment_settings, viewGroup, false);
        ((TextView) inflate.findViewById(R.id.introduction)).setText(new SpannableString(Html.fromHtml(p().getString(R.string.introduction2))));
        SharedPreferences x2 = e5.b.x(m());
        this.f3309d0 = x2.edit();
        CheckBox checkBox = (CheckBox) inflate.findViewById(R.id.checkBoxPower);
        checkBox.setVisibility(0);
        checkBox.setChecked(x2.getBoolean("power_saver", true));
        checkBox.setOnCheckedChangeListener(new e(0, this));
        this.f3310e0 = (TabLayout) inflate.findViewById(R.id.tabLayoutPictureChoose);
        int i7 = x2.getInt("default_picture", 0);
        this.f3308c0 = i7;
        TabLayout tabLayout = this.f3310e0;
        if (i7 != 0) {
            i6 = 1;
        }
        S2.h g = tabLayout.g(i6);
        if (g != null) {
            g.a();
        }
        TabLayout tabLayout2 = this.f3310e0;
        l lVar = new l(1, this);
        ArrayList arrayList = tabLayout2.f16317R;
        if (!arrayList.contains(lVar)) {
            arrayList.add(lVar);
        }
        SeekBar seekBar = (SeekBar) inflate.findViewById(R.id.seekBarRange);
        seekBar.setProgress(x2.getInt("range", 10));
        seekBar.setOnSeekBarChangeListener(new f(0, this));
        SeekBar seekBar2 = (SeekBar) inflate.findViewById(R.id.seekBarDelay);
        seekBar2.setProgress(x2.getInt("delay", 10));
        seekBar2.setOnSeekBarChangeListener(new f(1, this));
        CheckBox checkBox2 = (CheckBox) inflate.findViewById(R.id.checkBoxScroll);
        checkBox2.setChecked(x2.getBoolean("scroll", true));
        checkBox2.setOnCheckedChangeListener(new e(1, this));
        return inflate;
    }

    @Override // androidx.fragment.app.o
    public final void z() {
        this.f6183N = true;
    }
}
