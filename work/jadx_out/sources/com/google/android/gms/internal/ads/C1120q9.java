package com.google.android.gms.internal.ads;

import B1.C0035p;
import android.app.Activity;
import android.app.AlertDialog;
import android.content.Intent;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.net.Uri;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.Window;
import android.webkit.URLUtil;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.PopupWindow;
import android.widget.RelativeLayout;
import com.google.android.renderscript.R;
import java.util.Collections;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;
import r.C2044j;

/* renamed from: com.google.android.gms.internal.ads.q9, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1120q9 implements InterfaceC0944m9 {

    /* renamed from: n, reason: collision with root package name */
    public static final Map f13783n;

    /* renamed from: k, reason: collision with root package name */
    public final A1.a f13784k;

    /* renamed from: l, reason: collision with root package name */
    public final C1129qb f13785l;

    /* renamed from: m, reason: collision with root package name */
    public final Yi f13786m;

    /* JADX WARN: Type inference failed for: r2v2, types: [java.util.Map, r.j] */
    static {
        String[] strArr = {"resize", "playVideo", "storePicture", "createCalendarEvent", "setOrientationProperties", "closeResizedAd", "unload"};
        Integer[] numArr = {1, 2, 3, 4, 5, 6, 7};
        ?? c2044j = new C2044j(7);
        for (int i6 = 0; i6 < 7; i6++) {
            c2044j.put(strArr[i6], numArr[i6]);
        }
        f13783n = Collections.unmodifiableMap(c2044j);
    }

    public C1120q9(A1.a aVar, C1129qb c1129qb, Yi yi) {
        this.f13784k = aVar;
        this.f13785l = c1129qb;
        this.f13786m = yi;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:148:0x044e A[Catch: all -> 0x01c9, TryCatch #2 {all -> 0x01c9, blocks: (B:90:0x01be, B:92:0x01c2, B:93:0x01c7, B:95:0x01cc, B:97:0x01d6, B:98:0x01db, B:100:0x01dd, B:102:0x01eb, B:103:0x01f0, B:105:0x01f2, B:107:0x01fc, B:108:0x0201, B:110:0x0203, B:112:0x0211, B:113:0x0223, B:115:0x0231, B:116:0x0243, B:118:0x0251, B:119:0x0263, B:121:0x0271, B:122:0x0283, B:124:0x0291, B:125:0x029f, B:127:0x02ad, B:128:0x02af, B:130:0x02b3, B:132:0x02b7, B:134:0x02bf, B:137:0x02c7, B:140:0x0300, B:145:0x030e, B:148:0x044e, B:149:0x0453, B:151:0x0455, B:153:0x046f, B:155:0x0473, B:157:0x047e, B:158:0x04b2, B:172:0x0563, B:173:0x0596, B:175:0x05ae, B:176:0x05c8, B:178:0x05d0, B:179:0x05df, B:181:0x05fc, B:182:0x0626, B:183:0x062b, B:186:0x0623, B:189:0x062e, B:191:0x064c, B:192:0x065f, B:194:0x056a, B:195:0x0571, B:196:0x057a, B:197:0x0581, B:198:0x0587, B:199:0x0590, B:216:0x04af, B:217:0x0661, B:218:0x0666, B:220:0x0318, B:222:0x031c, B:235:0x0372, B:236:0x037c, B:238:0x03cf, B:240:0x03d3, B:242:0x03d7, B:245:0x03df, B:246:0x0380, B:247:0x038a, B:248:0x0391, B:249:0x039d, B:250:0x03a5, B:251:0x03b8, B:252:0x03c5, B:269:0x03ee, B:272:0x0429, B:275:0x0439, B:276:0x042f, B:278:0x0437, B:279:0x0420, B:281:0x0426, B:284:0x043e, B:286:0x0445, B:287:0x0668, B:288:0x066d, B:290:0x066f, B:291:0x0674), top: B:89:0x01be, inners: #0, #1 }] */
    /* JADX WARN: Removed duplicated region for block: B:151:0x0455 A[Catch: all -> 0x01c9, TryCatch #2 {all -> 0x01c9, blocks: (B:90:0x01be, B:92:0x01c2, B:93:0x01c7, B:95:0x01cc, B:97:0x01d6, B:98:0x01db, B:100:0x01dd, B:102:0x01eb, B:103:0x01f0, B:105:0x01f2, B:107:0x01fc, B:108:0x0201, B:110:0x0203, B:112:0x0211, B:113:0x0223, B:115:0x0231, B:116:0x0243, B:118:0x0251, B:119:0x0263, B:121:0x0271, B:122:0x0283, B:124:0x0291, B:125:0x029f, B:127:0x02ad, B:128:0x02af, B:130:0x02b3, B:132:0x02b7, B:134:0x02bf, B:137:0x02c7, B:140:0x0300, B:145:0x030e, B:148:0x044e, B:149:0x0453, B:151:0x0455, B:153:0x046f, B:155:0x0473, B:157:0x047e, B:158:0x04b2, B:172:0x0563, B:173:0x0596, B:175:0x05ae, B:176:0x05c8, B:178:0x05d0, B:179:0x05df, B:181:0x05fc, B:182:0x0626, B:183:0x062b, B:186:0x0623, B:189:0x062e, B:191:0x064c, B:192:0x065f, B:194:0x056a, B:195:0x0571, B:196:0x057a, B:197:0x0581, B:198:0x0587, B:199:0x0590, B:216:0x04af, B:217:0x0661, B:218:0x0666, B:220:0x0318, B:222:0x031c, B:235:0x0372, B:236:0x037c, B:238:0x03cf, B:240:0x03d3, B:242:0x03d7, B:245:0x03df, B:246:0x0380, B:247:0x038a, B:248:0x0391, B:249:0x039d, B:250:0x03a5, B:251:0x03b8, B:252:0x03c5, B:269:0x03ee, B:272:0x0429, B:275:0x0439, B:276:0x042f, B:278:0x0437, B:279:0x0420, B:281:0x0426, B:284:0x043e, B:286:0x0445, B:287:0x0668, B:288:0x066d, B:290:0x066f, B:291:0x0674), top: B:89:0x01be, inners: #0, #1 }] */
    @Override // com.google.android.gms.internal.ads.InterfaceC0944m9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void f(Object obj, Map map) {
        int i6;
        int[] iArr;
        char c6;
        int i7;
        char c7;
        int i8;
        int i9;
        int i10;
        int i11;
        String str;
        String str2;
        String str3;
        String str4;
        String str5;
        String str6;
        String str7;
        String str8;
        InterfaceC0306Ie interfaceC0306Ie = (InterfaceC0306Ie) obj;
        int intValue = ((Integer) f13783n.get((String) map.get("a"))).intValue();
        boolean z5 = true;
        if (intValue != 5) {
            if (intValue != 7) {
                if (this.f13784k.b()) {
                    if (intValue != 1) {
                        if (intValue != 3) {
                            if (intValue != 4) {
                                if (intValue != 5) {
                                    if (intValue != 6) {
                                        if (intValue != 7) {
                                            E1.k.g("Unknown MRAID command called.");
                                            return;
                                        }
                                    } else {
                                        this.f13785l.t(true);
                                        return;
                                    }
                                }
                            } else {
                                C1041ob c1041ob = new C1041ob(interfaceC0306Ie, map);
                                Activity activity = c1041ob.f13374p;
                                if (activity == null) {
                                    c1041ob.q("Activity context is not available.");
                                    return;
                                }
                                A1.r rVar = A1.r.f67A;
                                com.google.android.gms.ads.internal.util.J j6 = rVar.f70c;
                                Intent type = new Intent("android.intent.action.INSERT").setType("vnd.android.cursor.dir/event");
                                W1.w.f(type, "Intent can not be null");
                                if (activity.getPackageManager().queryIntentActivities(type, 0).isEmpty()) {
                                    c1041ob.q("This feature is not available on the device.");
                                    return;
                                }
                                AlertDialog.Builder i12 = com.google.android.gms.ads.internal.util.J.i(activity);
                                Resources b2 = rVar.g.b();
                                if (b2 != null) {
                                    str5 = b2.getString(R.string.s5);
                                } else {
                                    str5 = "Create calendar event";
                                }
                                i12.setTitle(str5);
                                if (b2 != null) {
                                    str6 = b2.getString(R.string.s6);
                                } else {
                                    str6 = "Allow Ad to create a calendar event?";
                                }
                                i12.setMessage(str6);
                                if (b2 != null) {
                                    str7 = b2.getString(R.string.f25183s3);
                                } else {
                                    str7 = "Accept";
                                }
                                i12.setPositiveButton(str7, new DialogInterfaceOnClickListenerC0997nb(c1041ob, 0));
                                if (b2 != null) {
                                    str8 = b2.getString(R.string.s4);
                                } else {
                                    str8 = "Decline";
                                }
                                i12.setNegativeButton(str8, new DialogInterfaceOnClickListenerC0997nb(c1041ob, 1));
                                i12.create().show();
                                return;
                            }
                        } else {
                            C1216sb c1216sb = new C1216sb(interfaceC0306Ie, map);
                            Activity activity2 = c1216sb.f14095o;
                            if (activity2 == null) {
                                c1216sb.q("Activity context is not available");
                                return;
                            }
                            A1.r rVar2 = A1.r.f67A;
                            com.google.android.gms.ads.internal.util.J j7 = rVar2.f70c;
                            if (((Boolean) com.bumptech.glide.d.l0(activity2, new CallableC1118q7(0))).booleanValue() && c2.b.a(activity2).f1829l.checkCallingOrSelfPermission("android.permission.WRITE_EXTERNAL_STORAGE") == 0) {
                                String str9 = (String) map.get("iurl");
                                if (TextUtils.isEmpty(str9)) {
                                    c1216sb.q("Image url cannot be empty.");
                                    return;
                                }
                                if (URLUtil.isValidUrl(str9)) {
                                    String lastPathSegment = Uri.parse(str9).getLastPathSegment();
                                    if (!TextUtils.isEmpty(lastPathSegment) && lastPathSegment.matches("([^\\s]+(\\.(?i)(jpg|png|gif|bmp|webp))$)")) {
                                        Resources b6 = rVar2.g.b();
                                        AlertDialog.Builder i13 = com.google.android.gms.ads.internal.util.J.i(activity2);
                                        if (b6 != null) {
                                            str = b6.getString(R.string.f25181s1);
                                        } else {
                                            str = "Save image";
                                        }
                                        i13.setTitle(str);
                                        if (b6 != null) {
                                            str2 = b6.getString(R.string.f25182s2);
                                        } else {
                                            str2 = "Allow Ad to store image in Picture gallery?";
                                        }
                                        i13.setMessage(str2);
                                        if (b6 != null) {
                                            str3 = b6.getString(R.string.f25183s3);
                                        } else {
                                            str3 = "Accept";
                                        }
                                        i13.setPositiveButton(str3, new Rm(c1216sb, str9, lastPathSegment));
                                        if (b6 != null) {
                                            str4 = b6.getString(R.string.s4);
                                        } else {
                                            str4 = "Decline";
                                        }
                                        i13.setNegativeButton(str4, new DialogInterfaceOnClickListenerC1172rb(0, c1216sb));
                                        i13.create().show();
                                        return;
                                    }
                                    c1216sb.q("Image type not recognized: ".concat(String.valueOf(lastPathSegment)));
                                    return;
                                }
                                c1216sb.q("Invalid image url: ".concat(String.valueOf(str9)));
                                return;
                            }
                            c1216sb.q("Feature is not supported by the device.");
                            return;
                        }
                    } else {
                        C1129qb c1129qb = this.f13785l;
                        synchronized (c1129qb.f13827w) {
                            try {
                                if (c1129qb.f13829y == null) {
                                    c1129qb.q("Not an activity context. Cannot resize.");
                                    return;
                                }
                                if (c1129qb.f13828x.f9850k.P() == null) {
                                    c1129qb.q("Webview is not yet available, size is not set.");
                                    return;
                                }
                                if (c1129qb.f13828x.f9850k.P().b()) {
                                    c1129qb.q("Is interstitial. Cannot resize an interstitial.");
                                    return;
                                }
                                if (c1129qb.f13828x.f9850k.p0()) {
                                    c1129qb.q("Cannot resize an expanded banner.");
                                    return;
                                }
                                if (!TextUtils.isEmpty((CharSequence) map.get("width"))) {
                                    com.google.android.gms.ads.internal.util.J j8 = A1.r.f67A.f70c;
                                    c1129qb.f13826v = com.google.android.gms.ads.internal.util.J.k((String) map.get("width"));
                                }
                                if (!TextUtils.isEmpty((CharSequence) map.get("height"))) {
                                    com.google.android.gms.ads.internal.util.J j9 = A1.r.f67A.f70c;
                                    c1129qb.f13823s = com.google.android.gms.ads.internal.util.J.k((String) map.get("height"));
                                }
                                if (!TextUtils.isEmpty((CharSequence) map.get("offsetX"))) {
                                    com.google.android.gms.ads.internal.util.J j10 = A1.r.f67A.f70c;
                                    c1129qb.f13824t = com.google.android.gms.ads.internal.util.J.k((String) map.get("offsetX"));
                                }
                                if (!TextUtils.isEmpty((CharSequence) map.get("offsetY"))) {
                                    com.google.android.gms.ads.internal.util.J j11 = A1.r.f67A.f70c;
                                    c1129qb.f13825u = com.google.android.gms.ads.internal.util.J.k((String) map.get("offsetY"));
                                }
                                if (!TextUtils.isEmpty((CharSequence) map.get("allowOffscreen"))) {
                                    c1129qb.f13820p = Boolean.parseBoolean((String) map.get("allowOffscreen"));
                                }
                                String str10 = (String) map.get("customClosePosition");
                                if (!TextUtils.isEmpty(str10)) {
                                    c1129qb.f13819o = str10;
                                }
                                if (c1129qb.f13826v >= 0 && c1129qb.f13823s >= 0) {
                                    Window window = c1129qb.f13829y.getWindow();
                                    if (window != null && window.getDecorView() != null) {
                                        com.google.android.gms.ads.internal.util.J j12 = A1.r.f67A.f70c;
                                        Activity activity3 = c1129qb.f13829y;
                                        int[] m5 = com.google.android.gms.ads.internal.util.J.m(activity3);
                                        C0035p c0035p = C0035p.f435f;
                                        int[] iArr2 = {c0035p.f436a.e(activity3, m5[0]), c0035p.f436a.e(activity3, m5[1])};
                                        int[] n2 = com.google.android.gms.ads.internal.util.J.n(c1129qb.f13829y);
                                        int i14 = iArr2[0];
                                        int i15 = iArr2[1];
                                        int i16 = c1129qb.f13826v;
                                        if (i16 >= 50 && i16 <= i14) {
                                            int i17 = c1129qb.f13823s;
                                            if (i17 >= 50 && i17 <= i15) {
                                                if (i17 == i15 && i16 == i14) {
                                                    E1.k.h("Cannot resize to a full-screen ad.");
                                                } else {
                                                    if (c1129qb.f13820p) {
                                                        String str11 = c1129qb.f13819o;
                                                        switch (str11.hashCode()) {
                                                            case -1364013995:
                                                                if (str11.equals("center")) {
                                                                    c7 = 2;
                                                                    break;
                                                                }
                                                                c7 = 65535;
                                                                break;
                                                            case -1012429441:
                                                                if (str11.equals("top-left")) {
                                                                    c7 = 0;
                                                                    break;
                                                                }
                                                                c7 = 65535;
                                                                break;
                                                            case -655373719:
                                                                if (str11.equals("bottom-left")) {
                                                                    c7 = 3;
                                                                    break;
                                                                }
                                                                c7 = 65535;
                                                                break;
                                                            case 1163912186:
                                                                if (str11.equals("bottom-right")) {
                                                                    c7 = 5;
                                                                    break;
                                                                }
                                                                c7 = 65535;
                                                                break;
                                                            case 1288627767:
                                                                if (str11.equals("bottom-center")) {
                                                                    c7 = 4;
                                                                    break;
                                                                }
                                                                c7 = 65535;
                                                                break;
                                                            case 1755462605:
                                                                if (str11.equals("top-center")) {
                                                                    c7 = 1;
                                                                    break;
                                                                }
                                                                c7 = 65535;
                                                                break;
                                                            default:
                                                                c7 = 65535;
                                                                break;
                                                        }
                                                        if (c7 != 0) {
                                                            if (c7 != 1) {
                                                                if (c7 != 2) {
                                                                    if (c7 != 3) {
                                                                        if (c7 != 4) {
                                                                            if (c7 != 5) {
                                                                                i8 = ((c1129qb.f13821q + c1129qb.f13824t) + i16) - 50;
                                                                                i9 = c1129qb.f13822r;
                                                                            } else {
                                                                                i8 = ((c1129qb.f13821q + c1129qb.f13824t) + i16) - 50;
                                                                                i11 = c1129qb.f13822r;
                                                                            }
                                                                        } else {
                                                                            i8 = ((c1129qb.f13821q + c1129qb.f13824t) + (i16 >> 1)) - 25;
                                                                            i11 = c1129qb.f13822r;
                                                                        }
                                                                    } else {
                                                                        i8 = c1129qb.f13821q + c1129qb.f13824t;
                                                                        i11 = c1129qb.f13822r;
                                                                    }
                                                                    i10 = ((i11 + c1129qb.f13825u) + i17) - 50;
                                                                } else {
                                                                    i8 = ((c1129qb.f13821q + c1129qb.f13824t) + (i16 >> 1)) - 25;
                                                                    i10 = ((c1129qb.f13822r + c1129qb.f13825u) + (i17 >> 1)) - 25;
                                                                }
                                                                if (i8 >= 0 && i8 + 50 <= i14 && i10 >= n2[0] && i10 + 50 <= n2[1]) {
                                                                    iArr = new int[]{c1129qb.f13821q + c1129qb.f13824t, c1129qb.f13822r + c1129qb.f13825u};
                                                                }
                                                            } else {
                                                                i8 = ((c1129qb.f13821q + c1129qb.f13824t) + (i16 >> 1)) - 25;
                                                                i9 = c1129qb.f13822r;
                                                            }
                                                        } else {
                                                            i8 = c1129qb.f13821q + c1129qb.f13824t;
                                                            i9 = c1129qb.f13822r;
                                                        }
                                                        i10 = i9 + c1129qb.f13825u;
                                                        if (i8 >= 0) {
                                                            iArr = new int[]{c1129qb.f13821q + c1129qb.f13824t, c1129qb.f13822r + c1129qb.f13825u};
                                                        }
                                                    } else {
                                                        Activity activity4 = c1129qb.f13829y;
                                                        int[] m6 = com.google.android.gms.ads.internal.util.J.m(activity4);
                                                        int[] iArr3 = {c0035p.f436a.e(activity4, m6[0]), c0035p.f436a.e(activity4, m6[1])};
                                                        int[] n5 = com.google.android.gms.ads.internal.util.J.n(c1129qb.f13829y);
                                                        int i18 = iArr3[0];
                                                        int i19 = c1129qb.f13821q + c1129qb.f13824t;
                                                        int i20 = c1129qb.f13822r + c1129qb.f13825u;
                                                        if (i19 < 0) {
                                                            i7 = 0;
                                                        } else {
                                                            int i21 = c1129qb.f13826v;
                                                            if (i19 + i21 > i18) {
                                                                i7 = i18 - i21;
                                                            } else {
                                                                i7 = i19;
                                                            }
                                                        }
                                                        int i22 = n5[0];
                                                        if (i20 < i22) {
                                                            i20 = i22;
                                                        } else {
                                                            int i23 = c1129qb.f13823s;
                                                            int i24 = i20 + i23;
                                                            int i25 = n5[1];
                                                            if (i24 > i25) {
                                                                i20 = i25 - i23;
                                                            }
                                                        }
                                                        iArr = new int[]{i7, i20};
                                                    }
                                                    if (iArr != null) {
                                                        c1129qb.q("Resize location out of screen or close button is not visible.");
                                                        return;
                                                    }
                                                    E1.f fVar = c0035p.f436a;
                                                    int n6 = E1.f.n(c1129qb.f13829y, c1129qb.f13826v);
                                                    int n7 = E1.f.n(c1129qb.f13829y, c1129qb.f13823s);
                                                    ViewParent parent = c1129qb.f13828x.getParent();
                                                    if (parent != null && (parent instanceof ViewGroup)) {
                                                        ViewGroup viewGroup = (ViewGroup) parent;
                                                        viewGroup.removeView(c1129qb.f13828x);
                                                        PopupWindow popupWindow = c1129qb.f13816D;
                                                        if (popupWindow == null) {
                                                            c1129qb.f13818F = viewGroup;
                                                            C0354Qe c0354Qe = c1129qb.f13828x;
                                                            c0354Qe.setDrawingCacheEnabled(true);
                                                            Bitmap createBitmap = Bitmap.createBitmap(c0354Qe.getDrawingCache());
                                                            c0354Qe.setDrawingCacheEnabled(false);
                                                            ImageView imageView = new ImageView(c1129qb.f13829y);
                                                            c1129qb.f13813A = imageView;
                                                            imageView.setImageBitmap(createBitmap);
                                                            c1129qb.f13830z = c1129qb.f13828x.f9850k.P();
                                                            c1129qb.f13818F.addView(c1129qb.f13813A);
                                                        } else {
                                                            popupWindow.dismiss();
                                                        }
                                                        RelativeLayout relativeLayout = new RelativeLayout(c1129qb.f13829y);
                                                        c1129qb.f13817E = relativeLayout;
                                                        relativeLayout.setBackgroundColor(0);
                                                        c1129qb.f13817E.setLayoutParams(new ViewGroup.LayoutParams(n6, n7));
                                                        PopupWindow popupWindow2 = new PopupWindow((View) c1129qb.f13817E, n6, n7, false);
                                                        c1129qb.f13816D = popupWindow2;
                                                        popupWindow2.setOutsideTouchable(false);
                                                        c1129qb.f13816D.setTouchable(true);
                                                        c1129qb.f13816D.setClippingEnabled(!c1129qb.f13820p);
                                                        c1129qb.f13817E.addView(c1129qb.f13828x, -1, -1);
                                                        c1129qb.f13814B = new LinearLayout(c1129qb.f13829y);
                                                        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(E1.f.n(c1129qb.f13829y, 50), E1.f.n(c1129qb.f13829y, 50));
                                                        String str12 = c1129qb.f13819o;
                                                        switch (str12.hashCode()) {
                                                            case -1364013995:
                                                                if (str12.equals("center")) {
                                                                    c6 = 2;
                                                                    break;
                                                                }
                                                                c6 = 65535;
                                                                break;
                                                            case -1012429441:
                                                                if (str12.equals("top-left")) {
                                                                    c6 = 0;
                                                                    break;
                                                                }
                                                                c6 = 65535;
                                                                break;
                                                            case -655373719:
                                                                if (str12.equals("bottom-left")) {
                                                                    c6 = 3;
                                                                    break;
                                                                }
                                                                c6 = 65535;
                                                                break;
                                                            case 1163912186:
                                                                if (str12.equals("bottom-right")) {
                                                                    c6 = 5;
                                                                    break;
                                                                }
                                                                c6 = 65535;
                                                                break;
                                                            case 1288627767:
                                                                if (str12.equals("bottom-center")) {
                                                                    c6 = 4;
                                                                    break;
                                                                }
                                                                c6 = 65535;
                                                                break;
                                                            case 1755462605:
                                                                if (str12.equals("top-center")) {
                                                                    c6 = 1;
                                                                    break;
                                                                }
                                                                c6 = 65535;
                                                                break;
                                                            default:
                                                                c6 = 65535;
                                                                break;
                                                        }
                                                        if (c6 != 0) {
                                                            if (c6 != 1) {
                                                                if (c6 != 2) {
                                                                    if (c6 != 3) {
                                                                        if (c6 != 4) {
                                                                            if (c6 != 5) {
                                                                                layoutParams.addRule(10);
                                                                                layoutParams.addRule(11);
                                                                            } else {
                                                                                layoutParams.addRule(12);
                                                                                layoutParams.addRule(11);
                                                                            }
                                                                        } else {
                                                                            layoutParams.addRule(12);
                                                                            layoutParams.addRule(14);
                                                                        }
                                                                    } else {
                                                                        layoutParams.addRule(12);
                                                                        layoutParams.addRule(9);
                                                                    }
                                                                } else {
                                                                    layoutParams.addRule(13);
                                                                }
                                                            } else {
                                                                layoutParams.addRule(10);
                                                                layoutParams.addRule(14);
                                                            }
                                                        } else {
                                                            layoutParams.addRule(10);
                                                            layoutParams.addRule(9);
                                                        }
                                                        c1129qb.f13814B.setOnClickListener(new ViewOnClickListenerC1085pb(c1129qb));
                                                        c1129qb.f13814B.setContentDescription("Close button");
                                                        c1129qb.f13817E.addView(c1129qb.f13814B, layoutParams);
                                                        try {
                                                            c1129qb.f13816D.showAtLocation(window.getDecorView(), 0, E1.f.n(c1129qb.f13829y, iArr[0]), E1.f.n(c1129qb.f13829y, iArr[1]));
                                                            int i26 = iArr[0];
                                                            int i27 = iArr[1];
                                                            Yi yi = c1129qb.f13815C;
                                                            if (yi != null) {
                                                                ((Qk) yi.f11062l).f9860c.g1(new Rh(2));
                                                            }
                                                            c1129qb.f13828x.P0(new I2.F(1, n6, n7));
                                                            int i28 = iArr[0];
                                                            int i29 = iArr[1] - com.google.android.gms.ads.internal.util.J.n(c1129qb.f13829y)[0];
                                                            try {
                                                                ((InterfaceC0306Ie) c1129qb.f9613l).b("onSizeChanged", new JSONObject().put("x", i28).put("y", i29).put("width", c1129qb.f13826v).put("height", c1129qb.f13823s));
                                                            } catch (JSONException unused) {
                                                                E1.k.f();
                                                            }
                                                            c1129qb.s("resized");
                                                            return;
                                                        } catch (RuntimeException e) {
                                                            c1129qb.q("Cannot show popup window: " + e.getMessage());
                                                            c1129qb.f13817E.removeView(c1129qb.f13828x);
                                                            ViewGroup viewGroup2 = c1129qb.f13818F;
                                                            if (viewGroup2 != null) {
                                                                viewGroup2.removeView(c1129qb.f13813A);
                                                                c1129qb.f13818F.addView(c1129qb.f13828x);
                                                                c1129qb.f13828x.P0(c1129qb.f13830z);
                                                            }
                                                            return;
                                                        }
                                                    }
                                                    c1129qb.q("Webview is detached, probably in the middle of a resize or expand.");
                                                    return;
                                                }
                                            } else {
                                                E1.k.h("Height is too small or too large.");
                                            }
                                        } else {
                                            E1.k.h("Width is too small or too large.");
                                        }
                                        iArr = null;
                                        if (iArr != null) {
                                        }
                                    }
                                    c1129qb.q("Activity context is not ready, cannot get window or decor view.");
                                    return;
                                }
                                c1129qb.q("Invalid width and height options. Cannot resize.");
                                return;
                            } catch (Throwable th) {
                                throw th;
                            }
                        }
                    }
                } else {
                    this.f13784k.a(null);
                    return;
                }
            }
            ((Qk) this.f13786m.f11062l).f9868m.f();
            return;
        }
        String str13 = (String) map.get("forceOrientation");
        if (map.containsKey("allowOrientationChange")) {
            z5 = Boolean.parseBoolean((String) map.get("allowOrientationChange"));
        }
        if (interfaceC0306Ie == null) {
            E1.k.h("AdWebView is null");
            return;
        }
        if ("portrait".equalsIgnoreCase(str13)) {
            i6 = 7;
        } else if ("landscape".equalsIgnoreCase(str13)) {
            i6 = 6;
        } else if (z5) {
            i6 = -1;
        } else {
            i6 = 14;
        }
        interfaceC0306Ie.I(i6);
    }
}
