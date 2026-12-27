package v3;

import android.content.ComponentName;
import android.content.Intent;
import android.content.ServiceConnection;
import android.content.pm.PackageManager;
import android.net.Uri;
import android.os.Build;
import android.os.Debug;
import android.os.Environment;
import android.os.IBinder;
import android.os.Process;
import com.google.android.gms.ads.internal.util.G;
import com.luutinhit.launcher6.testing.MemoryDumpActivity;
import com.luutinhit.launcher6.testing.MemoryTracker;
import java.io.BufferedInputStream;
import java.io.BufferedOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.zip.ZipEntry;
import java.util.zip.ZipOutputStream;

/* renamed from: v3.a, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class ServiceConnectionC2171a implements ServiceConnection {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ MemoryDumpActivity f24384a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ G f24385b;

    public ServiceConnectionC2171a(MemoryDumpActivity memoryDumpActivity, G g) {
        this.f24384a = memoryDumpActivity;
        this.f24385b = g;
    }

    /* JADX WARN: Removed duplicated region for block: B:50:0x0117  */
    @Override // android.content.ServiceConnection
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        ZipOutputStream zipOutputStream;
        String str;
        BufferedInputStream bufferedInputStream;
        MemoryTracker memoryTracker;
        char c6;
        MemoryTracker memoryTracker2 = ((b) iBinder).f24386k;
        int i6 = MemoryDumpActivity.f19144k;
        StringBuilder sb = new StringBuilder();
        ArrayList arrayList = new ArrayList();
        int myPid = Process.myPid();
        int[] iArr = memoryTracker2.f19147m;
        int[] copyOf = Arrays.copyOf(iArr, iArr.length);
        int length = copyOf.length;
        int i7 = 0;
        while (i7 < length) {
            int i8 = copyOf[i7];
            c cVar = (c) memoryTracker2.f19145k.get(i8);
            if (cVar != null) {
                sb.append("pid ");
                sb.append(i8);
                sb.append(": up=");
                memoryTracker = memoryTracker2;
                c6 = 1;
                sb.append(System.currentTimeMillis() - cVar.f24387a);
                sb.append(" pss=");
                sb.append(cVar.f24388b);
                sb.append(" uss=");
                sb.append(cVar.f24389c);
                sb.append("\n");
            } else {
                memoryTracker = memoryTracker2;
                c6 = 1;
            }
            if (i8 == myPid) {
                File externalStorageDirectory = Environment.getExternalStorageDirectory();
                Integer valueOf = Integer.valueOf(i8);
                Object[] objArr = new Object[2];
                objArr[0] = externalStorageDirectory;
                objArr[c6] = valueOf;
                String format = String.format("%s/launcher-memory-%d.ahprof", objArr);
                try {
                    Debug.dumpHprofData(format);
                } catch (IOException unused) {
                }
                arrayList.add(format);
            }
            i7++;
            memoryTracker2 = memoryTracker;
        }
        byte[] bArr = new byte[262144];
        String format2 = String.format("%s/hprof-%d.zip", Environment.getExternalStorageDirectory(), Long.valueOf(System.currentTimeMillis()));
        ZipOutputStream zipOutputStream2 = null;
        try {
            zipOutputStream = new ZipOutputStream(new BufferedOutputStream(new FileOutputStream(format2)));
            try {
                int size = arrayList.size();
                int i9 = 0;
                while (i9 < size) {
                    Object obj = arrayList.get(i9);
                    i9++;
                    String str2 = (String) obj;
                    try {
                        bufferedInputStream = new BufferedInputStream(new FileInputStream(str2));
                    } catch (Throwable th) {
                        th = th;
                        bufferedInputStream = null;
                    }
                    try {
                        zipOutputStream.putNextEntry(new ZipEntry(str2));
                        while (true) {
                            int read = bufferedInputStream.read(bArr, 0, 262144);
                            if (read <= 0) {
                                break;
                            } else {
                                zipOutputStream.write(bArr, 0, read);
                            }
                        }
                        zipOutputStream.closeEntry();
                        bufferedInputStream.close();
                    } catch (Throwable th2) {
                        th = th2;
                        bufferedInputStream.close();
                        throw th;
                    }
                }
                try {
                    zipOutputStream.close();
                } catch (IOException unused2) {
                }
            } catch (IOException unused3) {
                if (zipOutputStream != null) {
                    try {
                        zipOutputStream.close();
                    } catch (IOException unused4) {
                    }
                }
                format2 = null;
                MemoryDumpActivity memoryDumpActivity = this.f24384a;
                if (format2 != null) {
                }
                memoryDumpActivity.unbindService(this);
                this.f24385b.run();
            } catch (Throwable th3) {
                th = th3;
                zipOutputStream2 = zipOutputStream;
                if (zipOutputStream2 != null) {
                    try {
                        zipOutputStream2.close();
                    } catch (IOException unused5) {
                    }
                }
                throw th;
            }
        } catch (IOException unused6) {
            zipOutputStream = null;
        } catch (Throwable th4) {
            th = th4;
        }
        MemoryDumpActivity memoryDumpActivity2 = this.f24384a;
        if (format2 != null) {
            Intent intent = new Intent("android.intent.action.SEND");
            intent.setType("application/zip");
            PackageManager packageManager = memoryDumpActivity2.getPackageManager();
            intent.putExtra("android.intent.extra.SUBJECT", String.format("Launcher memory dump (%d)", Integer.valueOf(myPid)));
            try {
                str = packageManager.getPackageInfo(memoryDumpActivity2.getPackageName(), 0).versionName;
            } catch (PackageManager.NameNotFoundException unused7) {
                str = "?";
            }
            sb.append("\nApp version: ");
            sb.append(str);
            sb.append("\nBuild: ");
            sb.append(Build.DISPLAY);
            sb.append("\n");
            intent.putExtra("android.intent.extra.TEXT", sb.toString());
            intent.putExtra("android.intent.extra.STREAM", Uri.fromFile(new File(format2)));
            memoryDumpActivity2.startActivity(intent);
        }
        memoryDumpActivity2.unbindService(this);
        this.f24385b.run();
    }

    @Override // android.content.ServiceConnection
    public final void onServiceDisconnected(ComponentName componentName) {
    }
}
