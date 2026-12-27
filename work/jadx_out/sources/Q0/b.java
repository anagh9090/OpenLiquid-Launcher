package Q0;

import android.os.Build;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.ObjectOutputStream;
import java.util.HashSet;
import java.util.Iterator;
import r3.C2093a;
import s0.AbstractC2102d;
import s0.m;
import x0.C2230j;

/* loaded from: classes.dex */
public final class b extends AbstractC2102d {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f2665d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ b(m mVar, int i6) {
        super(mVar);
        this.f2665d = i6;
    }

    @Override // s0.p
    public final String b() {
        switch (this.f2665d) {
            case 0:
                return "INSERT OR IGNORE INTO `Dependency` (`work_spec_id`,`prerequisite_id`) VALUES (?,?)";
            case 1:
                return "INSERT OR REPLACE INTO `Preference` (`key`,`long_value`) VALUES (?,?)";
            case 2:
                return "INSERT OR REPLACE INTO `SystemIdInfo` (`work_spec_id`,`system_id`) VALUES (?,?)";
            case 3:
                return "INSERT OR IGNORE INTO `WorkName` (`name`,`work_spec_id`) VALUES (?,?)";
            case 4:
                return "INSERT OR REPLACE INTO `WorkProgress` (`work_spec_id`,`progress`) VALUES (?,?)";
            case 5:
                return "INSERT OR IGNORE INTO `WorkSpec` (`id`,`state`,`worker_class_name`,`input_merger_class_name`,`input`,`output`,`initial_delay`,`interval_duration`,`flex_duration`,`run_attempt_count`,`backoff_policy`,`backoff_delay_duration`,`period_start_time`,`minimum_retention_duration`,`schedule_requested_at`,`run_in_foreground`,`out_of_quota_policy`,`required_network_type`,`requires_charging`,`requires_device_idle`,`requires_battery_not_low`,`requires_storage_not_low`,`trigger_content_update_delay`,`trigger_max_content_delay`,`content_uri_triggers`) VALUES (?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?)";
            case 6:
                return "INSERT OR IGNORE INTO `WorkTag` (`tag`,`work_spec_id`) VALUES (?,?)";
            case 7:
                return "INSERT OR ABORT INTO `LeftPageWidget` (`widgetId`,`layoutId`,`order`,`size`,`type`) VALUES (nullif(?, 0),?,?,?,?)";
            default:
                return "INSERT OR REPLACE INTO `LeftPageWidget` (`widgetId`,`layoutId`,`order`,`size`,`type`) VALUES (nullif(?, 0),?,?,?,?)";
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:121:0x026e  */
    /* JADX WARN: Removed duplicated region for block: B:123:0x0274  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:117:0x0250 -> B:81:0x0268). Please report as a decompilation issue!!! */
    @Override // s0.AbstractC2102d
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void d(C2230j c2230j, Object obj) {
        int i6;
        int i7;
        Throwable th;
        ObjectOutputStream objectOutputStream;
        HashSet hashSet;
        String str;
        String str2;
        String str3;
        switch (this.f2665d) {
            case 0:
                a aVar = (a) obj;
                String str4 = aVar.f2663a;
                if (str4 == null) {
                    c2230j.h(1);
                } else {
                    c2230j.f(1, str4);
                }
                String str5 = aVar.f2664b;
                if (str5 == null) {
                    c2230j.h(2);
                    return;
                } else {
                    c2230j.f(2, str5);
                    return;
                }
            case 1:
                c cVar = (c) obj;
                String str6 = cVar.f2666a;
                if (str6 == null) {
                    c2230j.h(1);
                } else {
                    c2230j.f(1, str6);
                }
                Long l2 = cVar.f2667b;
                if (l2 == null) {
                    c2230j.h(2);
                    return;
                } else {
                    c2230j.o(2, l2.longValue());
                    return;
                }
            case 2:
                String str7 = ((d) obj).f2668a;
                if (str7 == null) {
                    c2230j.h(1);
                } else {
                    c2230j.f(1, str7);
                }
                c2230j.o(2, r0.f2669b);
                return;
            case 3:
                f fVar = (f) obj;
                fVar.getClass();
                c2230j.h(1);
                String str8 = fVar.f2671a;
                if (str8 == null) {
                    c2230j.h(2);
                    return;
                } else {
                    c2230j.f(2, str8);
                    return;
                }
            case 4:
                g gVar = (g) obj;
                String str9 = gVar.f2672a;
                if (str9 == null) {
                    c2230j.h(1);
                } else {
                    c2230j.f(1, str9);
                }
                byte[] c6 = J0.g.c(gVar.f2673b);
                if (c6 == null) {
                    c2230j.h(2);
                    return;
                } else {
                    c2230j.q(2, c6);
                    return;
                }
            case 5:
                i iVar = (i) obj;
                String str10 = iVar.f2676a;
                int i8 = 1;
                if (str10 == null) {
                    c2230j.h(1);
                } else {
                    c2230j.f(1, str10);
                }
                c2230j.o(2, com.bumptech.glide.d.W(iVar.f2677b));
                String str11 = iVar.f2678c;
                if (str11 == null) {
                    c2230j.h(3);
                } else {
                    c2230j.f(3, str11);
                }
                String str12 = iVar.f2679d;
                if (str12 == null) {
                    c2230j.h(4);
                } else {
                    c2230j.f(4, str12);
                }
                byte[] c7 = J0.g.c(iVar.e);
                if (c7 == null) {
                    c2230j.h(5);
                } else {
                    c2230j.q(5, c7);
                }
                byte[] c8 = J0.g.c(iVar.f2680f);
                if (c8 == null) {
                    c2230j.h(6);
                } else {
                    c2230j.q(6, c8);
                }
                c2230j.o(7, iVar.g);
                c2230j.o(8, iVar.f2681h);
                c2230j.o(9, iVar.f2682i);
                c2230j.o(10, iVar.f2684k);
                int i9 = iVar.f2685l;
                int a6 = u.f.a(i9);
                if (a6 != 0) {
                    if (a6 == 1) {
                        i6 = 1;
                    } else {
                        StringBuilder sb = new StringBuilder("Could not convert ");
                        if (i9 != 1) {
                            if (i9 != 2) {
                                str3 = "null";
                            } else {
                                str3 = "LINEAR";
                            }
                        } else {
                            str3 = "EXPONENTIAL";
                        }
                        sb.append(str3);
                        sb.append(" to int");
                        throw new IllegalArgumentException(sb.toString());
                    }
                } else {
                    i6 = 0;
                }
                c2230j.o(11, i6);
                c2230j.o(12, iVar.f2686m);
                c2230j.o(13, iVar.f2687n);
                c2230j.o(14, iVar.f2688o);
                c2230j.o(15, iVar.f2689p);
                c2230j.o(16, iVar.f2690q ? 1L : 0L);
                int i10 = iVar.f2691r;
                int a7 = u.f.a(i10);
                if (a7 != 0) {
                    if (a7 == 1) {
                        i7 = 1;
                    } else {
                        StringBuilder sb2 = new StringBuilder("Could not convert ");
                        if (i10 != 1) {
                            if (i10 != 2) {
                                str2 = "null";
                            } else {
                                str2 = "DROP_WORK_REQUEST";
                            }
                        } else {
                            str2 = "RUN_AS_NON_EXPEDITED_WORK_REQUEST";
                        }
                        sb2.append(str2);
                        sb2.append(" to int");
                        throw new IllegalArgumentException(sb2.toString());
                    }
                } else {
                    i7 = 0;
                }
                c2230j.o(17, i7);
                J0.c cVar2 = iVar.f2683j;
                if (cVar2 != null) {
                    int i11 = cVar2.f1752a;
                    int a8 = u.f.a(i11);
                    if (a8 != 0) {
                        if (a8 != 1) {
                            if (a8 != 2) {
                                if (a8 != 3) {
                                    if (a8 != 4) {
                                        if (Build.VERSION.SDK_INT >= 30 && i11 == 6) {
                                            i8 = 5;
                                        } else {
                                            StringBuilder sb3 = new StringBuilder("Could not convert ");
                                            switch (i11) {
                                                case 1:
                                                    str = "NOT_REQUIRED";
                                                    break;
                                                case 2:
                                                    str = "CONNECTED";
                                                    break;
                                                case 3:
                                                    str = "UNMETERED";
                                                    break;
                                                case 4:
                                                    str = "NOT_ROAMING";
                                                    break;
                                                case 5:
                                                    str = "METERED";
                                                    break;
                                                case 6:
                                                    str = "TEMPORARILY_UNMETERED";
                                                    break;
                                                default:
                                                    str = "null";
                                                    break;
                                            }
                                            sb3.append(str);
                                            sb3.append(" to int");
                                            throw new IllegalArgumentException(sb3.toString());
                                        }
                                    } else {
                                        i8 = 4;
                                    }
                                } else {
                                    i8 = 3;
                                }
                            } else {
                                i8 = 2;
                            }
                        }
                    } else {
                        i8 = 0;
                    }
                    c2230j.o(18, i8);
                    c2230j.o(19, cVar2.f1753b ? 1L : 0L);
                    c2230j.o(20, cVar2.f1754c ? 1L : 0L);
                    c2230j.o(21, cVar2.f1755d ? 1L : 0L);
                    c2230j.o(22, cVar2.e ? 1L : 0L);
                    c2230j.o(23, cVar2.f1756f);
                    c2230j.o(24, cVar2.g);
                    J0.e eVar = cVar2.f1757h;
                    byte[] bArr = null;
                    r4 = null;
                    ObjectOutputStream objectOutputStream2 = null;
                    if (eVar.f1760a.size() != 0) {
                        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                        try {
                            try {
                                try {
                                    objectOutputStream = new ObjectOutputStream(byteArrayOutputStream);
                                    hashSet = eVar.f1760a;
                                } catch (IOException e) {
                                    e = e;
                                }
                            } catch (Throwable th2) {
                                th = th2;
                            }
                        } catch (IOException e4) {
                            e4.printStackTrace();
                        }
                        try {
                            objectOutputStream.writeInt(hashSet.size());
                            Iterator it = hashSet.iterator();
                            while (it.hasNext()) {
                                J0.d dVar = (J0.d) it.next();
                                objectOutputStream.writeUTF(dVar.f1758a.toString());
                                objectOutputStream.writeBoolean(dVar.f1759b);
                            }
                            try {
                                objectOutputStream.close();
                            } catch (IOException e6) {
                                e6.printStackTrace();
                            }
                            byteArrayOutputStream.close();
                        } catch (IOException e7) {
                            e = e7;
                            objectOutputStream2 = objectOutputStream;
                            e.printStackTrace();
                            if (objectOutputStream2 != null) {
                                try {
                                    objectOutputStream2.close();
                                } catch (IOException e8) {
                                    e8.printStackTrace();
                                }
                            }
                            byteArrayOutputStream.close();
                            bArr = byteArrayOutputStream.toByteArray();
                            if (bArr != null) {
                            }
                        } catch (Throwable th3) {
                            th = th3;
                            objectOutputStream2 = objectOutputStream;
                            if (objectOutputStream2 != null) {
                                try {
                                    objectOutputStream2.close();
                                } catch (IOException e9) {
                                    e9.printStackTrace();
                                }
                            }
                            try {
                                byteArrayOutputStream.close();
                                throw th;
                            } catch (IOException e10) {
                                e10.printStackTrace();
                                throw th;
                            }
                        }
                        bArr = byteArrayOutputStream.toByteArray();
                    }
                    if (bArr != null) {
                        c2230j.h(25);
                        return;
                    } else {
                        c2230j.q(25, bArr);
                        return;
                    }
                }
                c2230j.h(18);
                c2230j.h(19);
                c2230j.h(20);
                c2230j.h(21);
                c2230j.h(22);
                c2230j.h(23);
                c2230j.h(24);
                c2230j.h(25);
                return;
            case 6:
                k kVar = (k) obj;
                String str13 = kVar.f2699a;
                if (str13 == null) {
                    c2230j.h(1);
                } else {
                    c2230j.f(1, str13);
                }
                String str14 = kVar.f2700b;
                if (str14 == null) {
                    c2230j.h(2);
                    return;
                } else {
                    c2230j.f(2, str14);
                    return;
                }
            case 7:
                C2093a c2093a = (C2093a) obj;
                c2230j.o(1, c2093a.f23900a);
                c2230j.o(2, c2093a.f23901b);
                c2230j.o(3, c2093a.f23902c);
                c2230j.o(4, c2093a.f23903d);
                c2230j.o(5, c2093a.e);
                return;
            default:
                C2093a c2093a2 = (C2093a) obj;
                c2230j.o(1, c2093a2.f23900a);
                c2230j.o(2, c2093a2.f23901b);
                c2230j.o(3, c2093a2.f23902c);
                c2230j.o(4, c2093a2.f23903d);
                c2230j.o(5, c2093a2.e);
                return;
        }
    }
}
