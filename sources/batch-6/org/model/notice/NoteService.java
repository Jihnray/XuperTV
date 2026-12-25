package org.model.notice;

import android.os.Handler;
import android.text.TextUtils;
import com.google.gson.Gson;
import com.google.gson.JsonSyntaxException;
import java.util.Arrays;
import java.util.List;
import java.util.Locale;
import java.util.Timer;
import java.util.TimerTask;
import okhttp3.Dns;
import okhttp3.Interceptor;
import ve.a;
import ve.b;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public class NoteService {
    public static final int MSG_HIDE_NOTICE = 80;
    public static final int MSG_SHOW_CHANNEL_NOTICE = 96;
    public static final int MSG_SHOW_NOTICE = 64;
    public static String NOTICE_SERVER = null;
    public static String NOTICE_SERVER_MAIN = null;
    public static String NOTICE_SERVER_SECOND = null;
    public static final String NOTICE_URL = "http://%s/notice/api/get_notice?pkg=%s&v=%s&sn=%s&userId=%s";
    public static final String NOTICE_URL_EN = "http://%s/notice/api/get_notice?pkg=%s&v=%s&language=en";
    public static final String TEST_SERVER = "192.168.1.16:7000";
    private static OnBusinessFailureCallback mCallback;
    private static Dns mDns;
    private static Interceptor mInterceptor;
    public static Timer mTimer;
    private int mAppVerCode;
    private String mChannelName;
    private String mDefaultLanguage;
    private Handler mHandler;
    public int mLoopTime;
    private String mPackageName;
    private String mSn;
    private String mUserId;
    public final String TAG = "NoteService";
    private NoteInfo noteInfo = new NoteInfo();
    private NoteInner CurChannelNotice = null;
    private boolean isChangeServer = true;

    public interface OnBusinessFailureCallback {
        void onBusinessFailure();
    }

    public interface OnNoteInfoDataListener {
        void OnNoteInfoDataReceived(NoteInfo noteInfo);
    }

    private void downloadNoteInfo(String str) {
        OnBusinessFailureCallback onBusinessFailureCallback;
        String strA = a.a(str, mDns, mInterceptor);
        if (TextUtils.isEmpty(strA) && this.isChangeServer) {
            this.isChangeServer = false;
            NOTICE_SERVER = NOTICE_SERVER_SECOND;
            setRequsetUrl(this.mPackageName, this.mAppVerCode, this.mSn, this.mUserId);
        }
        if (TextUtils.isEmpty(strA)) {
            b.a("NoteService", "notice is null");
            if (NOTICE_SERVER != NOTICE_SERVER_SECOND || (onBusinessFailureCallback = mCallback) == null) {
                return;
            }
            onBusinessFailureCallback.onBusinessFailure();
            return;
        }
        b.a("NoteService", "notice=" + strA);
        try {
            NoteInfo noteInfo = (NoteInfo) new Gson().fromJson(strA, NoteInfo.class);
            this.noteInfo = noteInfo;
            if (noteInfo != null) {
                b.a("NoteService", "noteInfo:" + this.noteInfo.toString());
            }
            CheckChannelNote(this.mChannelName);
            executeInfo();
        } catch (JsonSyntaxException e) {
            e.printStackTrace();
        } catch (IllegalStateException e2) {
            e2.printStackTrace();
        } catch (Exception e3) {
            e3.printStackTrace();
        }
    }

    private void executeInfo() {
        Handler handler = this.mHandler;
        if (handler != null) {
            this.mHandler.sendMessage(handler.obtainMessage(64));
        }
    }

    public static void initNotService(Dns dns, String str, String str2, Interceptor interceptor, OnBusinessFailureCallback onBusinessFailureCallback) {
        mDns = dns;
        NOTICE_SERVER_MAIN = str;
        NOTICE_SERVER_SECOND = str2;
        mInterceptor = interceptor;
        mCallback = onBusinessFailureCallback;
    }

    public void NoticeClose() {
        Timer timer = mTimer;
        if (timer != null) {
            timer.cancel();
            mTimer = null;
        }
        this.noteInfo = null;
        this.CurChannelNotice = null;
    }

    public NoteInner getChannelNote() {
        return this.CurChannelNotice;
    }

    public NoteInfo getSystemNote() {
        return this.noteInfo;
    }

    public boolean hasChannelNote() {
        return this.CurChannelNotice != null;
    }

    public boolean hasSystemNote() {
        NoteInfo noteInfo = this.noteInfo;
        return (noteInfo == null || noteInfo.getStatus() == null || !this.noteInfo.getStatus().equals("1")) ? false : true;
    }

    public void setChannelName(String str) {
        this.mChannelName = str;
    }

    public NoteService(int i, String str, int i2, String str2, String str3, String str4, Handler handler) {
        this.mLoopTime = 20;
        this.mPackageName = str;
        this.mAppVerCode = i2;
        this.mSn = str2;
        this.mUserId = str3;
        this.mDefaultLanguage = str4;
        NOTICE_SERVER = NOTICE_SERVER_MAIN;
        this.mHandler = handler;
        if (i > 0) {
            this.mLoopTime = i;
        }
        mTimer = new Timer();
        mTimer.schedule(new TimerTask() { // from class: org.model.notice.NoteService.1
            @Override // java.util.TimerTask, java.lang.Runnable
            public void run() {
                NoteService noteService = NoteService.this;
                noteService.setRequsetUrl(noteService.mPackageName, NoteService.this.mAppVerCode, NoteService.this.mSn, NoteService.this.mUserId);
            }
        }, 0L, this.mLoopTime * 60 * 1000);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setRequsetUrl(String str, int i, String str2, String str3) {
        String str4;
        String language = Locale.getDefault().getLanguage();
        if (language == null || language.isEmpty()) {
            language = this.mDefaultLanguage;
        }
        if (!TextUtils.isEmpty(language)) {
            str4 = "http://%s/notice/api/get_notice?pkg=%s&v=%s&sn=%s&userId=%s&language=" + language;
        } else {
            str4 = null;
        }
        String str5 = String.format(Locale.US, str4, NOTICE_SERVER, str, Integer.valueOf(i), str2, str3);
        b.a("NoteService", "url: " + str5);
        downloadNoteInfo(str5);
    }

    public void CheckChannelNote(String str) {
        NoteInfo noteInfo;
        List<NoteInner> inner;
        if (!TextUtils.isEmpty(str) && (noteInfo = this.noteInfo) != null && (inner = noteInfo.getInner()) != null) {
            for (int i = 0; i < inner.size(); i++) {
                List<String> channels = inner.get(i).getChannels();
                if (channels != null && channels.size() > 0) {
                    String[] strArr = new String[channels.size()];
                    for (int i2 = 0; i2 < channels.size(); i2++) {
                        strArr[i2] = channels.get(i2);
                    }
                    Arrays.sort(strArr);
                    if (Arrays.binarySearch(strArr, str) >= 0) {
                        this.CurChannelNotice = inner.get(i);
                    } else {
                        this.CurChannelNotice = null;
                    }
                }
            }
        }
    }
}
