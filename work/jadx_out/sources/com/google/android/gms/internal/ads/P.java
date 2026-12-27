package com.google.android.gms.internal.ads;

import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* loaded from: classes.dex */
public final class P {

    /* renamed from: c, reason: collision with root package name */
    public static final Pattern f9679c = Pattern.compile("^ [0-9a-fA-F]{8} ([0-9a-fA-F]{8}) ([0-9a-fA-F]{8})");

    /* renamed from: a, reason: collision with root package name */
    public int f9680a = -1;

    /* renamed from: b, reason: collision with root package name */
    public int f9681b = -1;

    public final void a(C1471y9 c1471y9) {
        int i6 = 0;
        while (true) {
            InterfaceC1032o9[] interfaceC1032o9Arr = c1471y9.f15512k;
            if (i6 < interfaceC1032o9Arr.length) {
                InterfaceC1032o9 interfaceC1032o9 = interfaceC1032o9Arr[i6];
                if (interfaceC1032o9 instanceof L0) {
                    L0 l02 = (L0) interfaceC1032o9;
                    if ("iTunSMPB".equals(l02.f9132m) && b(l02.f9133n)) {
                        return;
                    }
                } else if (interfaceC1032o9 instanceof Q0) {
                    Q0 q02 = (Q0) interfaceC1032o9;
                    if ("com.apple.iTunes".equals(q02.f9808l) && "iTunSMPB".equals(q02.f9809m) && b(q02.f9810n)) {
                        return;
                    }
                } else {
                    continue;
                }
                i6++;
            } else {
                return;
            }
        }
    }

    public final boolean b(String str) {
        Matcher matcher = f9679c.matcher(str);
        if (matcher.find()) {
            try {
                String group = matcher.group(1);
                int i6 = AbstractC1230sp.f14158a;
                int parseInt = Integer.parseInt(group, 16);
                int parseInt2 = Integer.parseInt(matcher.group(2), 16);
                if (parseInt > 0 || parseInt2 > 0) {
                    this.f9680a = parseInt;
                    this.f9681b = parseInt2;
                    return true;
                }
                return false;
            } catch (NumberFormatException unused) {
                return false;
            }
        }
        return false;
    }
}
