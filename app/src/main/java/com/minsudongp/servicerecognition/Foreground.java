package com.minsudongp.servicerecognition;
import android.Manifest;
import android.app.Notification;
import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.app.PendingIntent;
import android.app.Service;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.graphics.Color;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.IBinder;
import android.speech.RecognitionListener;
import android.speech.RecognizerIntent;
import android.speech.SpeechRecognizer;
import android.util.Log;
import android.widget.Toast;

import androidx.core.app.ActivityCompat;
import androidx.core.app.NotificationCompat;
import androidx.core.content.ContextCompat;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class Foreground extends Service {
    private static final String TAG = "ForegroundTag";

    static final String PHONE_NUMBER = "01054041128";

    // Notification
    private static final int NOTI_ID = 1;

    // STT
    private Intent intent;
    private SpeechRecognizer mRecognizer;

    private List<String> emergencyTxtList = new ArrayList<>(Arrays.asList("테스트","때리지 마","거기 까지 해",
            "거기 까지만 해",
            "거기 까지만해",
            "거기까지 해",
            "거기까지만 해",
            "거기까지해",
            "경찰 부른다",
            "경찰 불러",
            "경찰 불러주세요",
            "경찰에 연락해주세요",
            "고통스러워",
            "그만 괴롭혀",
            "그만 괴롭히라고",
            "그만 때려",
            "그만 때리라고",
            "그만 좀 괴롭혀",
            "그만 하라고",
            "그만 하라니까",
            "그만 하라니깐",
            "그만 하세요",
            "그만 하시라니까요",
            "그만 해",
            "그만 해줘",
            "그만둬",
            "그만때려",
            "그만때리라고",
            "그만좀 괴롭혀",
            "그만하라고",
            "그만하라니깐",
            "그만하세요",
            "그만하시라니까요",
            "그만해",
            "그만해라",
            "그만해요",
            "그만해줘",
            "나 가야해",
            "나 좀 살려도",
            "나 좀 살려주랑께",
            "나 좀 살려주야",
            "나 좀 살려주유",
            "나 좀 살려주이소",
            "나 좀 살려줍서",
            "나 좀 살려줍써",
            "나 좀 살려줘",
            "나 좀 살려줘야",
            "나 좀 살려줘여",
            "나 좀 살려줘요",
            "나 좀 살려줘유",
            "나 좀 살리도",
            "나 좀 살리죠",
            "나 좀 살리주",
            "나 좀 살리주랑께",
            "나 좀 살리주야",
            "나 좀 살리주이소",
            "나 협박받고 있어요",
            "나한테 손대지마",
            "나한테 이러지마",
            "내 좀 나 좀 살려도",
            "내 좀 나 좀 살려주랑께",
            "내 좀 나 좀 살려주야",
            "내 좀 나 좀 살려주유",
            "내 좀 나 좀 살려주이소",
            "내 좀 나 좀 살려줍서",
            "내 좀 나 좀 살려줍써",
            "내 좀 나 좀 살려줘야",
            "내 좀 나 좀 살려줘여",
            "내 좀 나 좀 살려줘요",
            "내 좀 나 좀 살려줘유",
            "내 좀 나 좀 살리도",
            "내 좀 나 좀 살리죠",
            "내 좀 나 좀 살리주",
            "내 좀 나 좀 살리주랑께",
            "내 좀 나 좀 살리주야",
            "내 좀 나 좀 살리주이소",
            "내 좀 살려도",
            "너무 아파",
            "너무 힘들어",
            "누가 좀 도와줘요",
            "다른 남자",
            "다른 남자 만나지 말라그랬지",
            "다칠 것 같아요",
            "당장 도와주세요",
            "도와 줘",
            "도와주세요",
            "도와줘",
            "뒤질래",
            "때리지 말라고",
            "때리지 말라니깐",
            "때리지마",
            "떄리지 말라니까",
            "막아주세요",
            "말라그랬지",
            "멈춰",
            "무서워",
            "무서워요",
            "살려 줘",
            "살려 줘 제발",
            "살려도",
            "살려조",
            "살려주랑께",
            "살려주세요",
            "살려주야",
            "살려주유",
            "살려주이소",
            "살려줍서",
            "살려줍써",
            "살려줘",
            "살려줘 제발",
            "살려줘야",
            "살려줘여",
            "살려줘요",
            "살려줘유",
            "살려쥬",
            "살리도",
            "살리죠",
            "살리주",
            "살리주랑께",
            "살리주야",
            "살리주이소",
            "손 떼",
            "손치워",
            "신고 한다했어",
            "신고 할거야",
            "신고한다",
            "신고할거야",
            "신고해주세요",
            "싫다 했잖아",
            "싫다 했잖아요",
            "싫다고",
            "싫다니까",
            "싫다니까요",
            "아파",
            "아프다고",
            "아프다니까",
            "억지로 하지 말라고",
            "억지로 하지마",
            "여기서 구해줘요",
            "여기서 나가게 해주세요",
            "위급해요",
            "위협받고 있어요",
            "응급상황이에요",
            "이 사람을 막아주세요",
            "잘못했어",
            "잘못했어요",
            "적당히 좀 해",
            "적당히 좀해",
            "적당히좀 해",
            "적당히해",
            "제발 그만",
            "제발 그만해",
            "제발 멈춰",
            "제발 멈춰줘",
            "제발 살려줘",
            "죽고",
            "죽여 줘",
            "죽여버린다",
            "죽여줘",
            "죽을 것 같아요",
            "죽을래",
            "죽인다",
            "죽일까",
            "지금 위험해요",
            "진짜 그만해",
            "진짜 하지마",
            "큰일날 것 같아요",
            "큰일났어요",
            "팬다",
            "팰까",
            "폭력 쓰지마",
            "하지 마",
            "하지 말라니까",
            "하지 말라니깐",
            "하지마",
            "하지말라니깐",
            "힘들다 했잖아",
            "힘들다고",
            "힘들어",
            "죽여 버린다",
            "폭력 쓰지 마",
            "때린다",
            "억지로 하지 마",
            "나한테 소내지 마",
            "나한테 이러지 마",
            "떄리지 마",
            "진짜 하지 마",
            "폭력 쓰지 마",
            "그만해 줘",
            "살려 주라니까",
            "씨발년아",
            "개 같은 년아",
            "씨발새끼야",
            "씨발 새끼야",
            "느자구없는새끼",
            "느작 없는 새끼",
            "개 같은 놈아",
            "쓰레기 같은 놈",
            "씨* 새끼야",
            "씨발 새끼",
            "씨* 새끼",
            "누적 없는 새끼",
            "느자고 없는 새끼",
            "병신",
            "병신 새끼",
            "쓰레기 같은 새끼",
            "개 같은 년",
            "개 같은 놈",
            "쓰레기 새끼",
            "병신 같은 놈",
            "병* 같은 놈"));

    public Foreground() {
    }

    @Override
    public IBinder onBind(Intent intent) {
        // TODO: Return the communication channel to the service.
        throw new UnsupportedOperationException("Not yet implemented");
    }

    @Override
    public void onCreate() {
        super.onCreate();

        // RecognizerIntent 생성
        intent = new Intent(RecognizerIntent.ACTION_RECOGNIZE_SPEECH);
        intent.putExtra(RecognizerIntent.EXTRA_CALLING_PACKAGE, getPackageName());
        intent.putExtra(RecognizerIntent.EXTRA_LANGUAGE, "ko-KR");

        createNotification();
        startSTT();
    }

    private void startSTT(){
        stopSTT();

        mRecognizer = SpeechRecognizer.createSpeechRecognizer(this);
        mRecognizer.setRecognitionListener(listener);
        mRecognizer.startListening(intent);
    }

    private void stopSTT(){
        if (mRecognizer != null){
            mRecognizer.destroy();
            mRecognizer = null;
        }
    }

    private RecognitionListener listener = new RecognitionListener() {
        @Override
        public void onReadyForSpeech(Bundle bundle) {
            // 준비
        }

        @Override
        public void onBeginningOfSpeech() {
            // 시작
        }

        @Override
        public void onRmsChanged(float v) {
            // 입력받는 소리의 크기
        }

        @Override
        public void onBufferReceived(byte[] bytes) {
            // 인식된 단어를 buffer에 담음
        }

        @Override
        public void onEndOfSpeech() {
            // 중지
        }

        @Override
        public void onError(int i) {
// 네트워크 또는 인식 오류가 발생했을 때 호출
            String message;
            switch (i) {
                case SpeechRecognizer.ERROR_AUDIO:
                    message = "오디오 에러";
                    break;
                case SpeechRecognizer.ERROR_CLIENT:
                    message = "클라이언트 에러";
                    break;
                case SpeechRecognizer.ERROR_INSUFFICIENT_PERMISSIONS:
                    message = "퍼미션 없음";
                    break;
                case SpeechRecognizer.ERROR_NETWORK:
                    message = "네트워크 에러";
                    break;
                case SpeechRecognizer.ERROR_NETWORK_TIMEOUT:
                    message = "네트웍 타임아웃";
                    break;
                case SpeechRecognizer.ERROR_NO_MATCH:
                    message = "찾을 수 없음";
                    break;
                case SpeechRecognizer.ERROR_RECOGNIZER_BUSY:
                    message = "RECOGNIZER 가 바쁨";
                    break;
                case SpeechRecognizer.ERROR_SERVER:
                    message = "서버 에러";
                    break;
                case SpeechRecognizer.ERROR_SPEECH_TIMEOUT:
                    message = "시간초과";
                    break;
                default:
                    message = "알 수 없는 오류";
                    break;
            }

            Log.d(TAG, "["+message+"] 에러 발생");
            startSTT();
        }

        @Override
        public void onResults(Bundle results) {
            ArrayList<String> matches = results.getStringArrayList(SpeechRecognizer.RESULTS_RECOGNITION);
            Toast.makeText(Foreground.this, matches.get(0), Toast.LENGTH_SHORT).show();
            boolean restartFlag =true;
            for(int i=0;i<matches.size();i++){
                for(int j=0;j<emergencyTxtList.size();j++){
                    if(matches.get(i).trim().indexOf(emergencyTxtList.get(j))>-1){
                        restartFlag = false;
                    }
                    if(matches.get(i).trim().indexOf(emergencyTxtList.get(j).trim())>-1){
                        restartFlag = false;
                    }
                }
            }
            if(restartFlag)
                startSTT();
            else{
                MySoundPlayer.initSounds(getApplicationContext());
                try {
                    Thread.sleep(3000);
                } catch (InterruptedException e) {
                    throw new RuntimeException(e);
                }
                MySoundPlayer.play(MySoundPlayer.DING_DONG);
                try {
                    Thread.sleep(2000);
                } catch (InterruptedException e) {
                    throw new RuntimeException(e);
                }
                Intent callIntent = new Intent(Intent.ACTION_CALL);
                callIntent.addFlags(Intent.FLAG_ACTIVITY_NEW_TASK); // 1줄 추가함
                callIntent.setData(Uri.parse("tel:" + PHONE_NUMBER));
                startActivity(callIntent);
                stopSTT();
            }
        }

        @Override
        public void onPartialResults(Bundle bundle) {
            // 부분 인식 결과
        }

        @Override
        public void onEvent(int i, Bundle bundle) {
            // 향후 이벤트 추가 예약
        }
    };

    private void createNotification() {

        NotificationCompat.Builder builder = new NotificationCompat.Builder(this, "default");

        builder.setSmallIcon(R.mipmap.ic_launcher);
        builder.setContentTitle("STT 변환");
        builder.setContentText("음성인식 중..");

        builder.setColor(Color.RED);

        Intent notificationIntent = new Intent(this, MainActivity.class);
        notificationIntent.addFlags(Intent.FLAG_ACTIVITY_NEW_TASK | Intent.FLAG_ACTIVITY_SINGLE_TOP);
        PendingIntent pendingIntent = PendingIntent.getActivity(this, 0, notificationIntent, 0);

        builder.setContentIntent(pendingIntent); // 알림 클릭 시 이동

        // 알림 표시
        NotificationManager notificationManager = (NotificationManager) this.getSystemService(Context.NOTIFICATION_SERVICE);
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
            notificationManager.createNotificationChannel(new NotificationChannel("default", "기본 채널", NotificationManager.IMPORTANCE_DEFAULT));
        }

        notificationManager.notify(NOTI_ID, builder.build()); // id : 정의해야하는 각 알림의 고유한 int값
        Notification notification = builder.build();
        startForeground(NOTI_ID, notification);
    }

    @Override
    public void onDestroy() {
        super.onDestroy();

        if(mRecognizer != null){
            mRecognizer.stopListening();
            mRecognizer.destroy();
            mRecognizer = null;
        }
    }
}