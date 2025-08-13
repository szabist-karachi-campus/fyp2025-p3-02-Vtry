// using UnityEngine;
// using UnityEngine.UI;

// public class BackButtonHandler : MonoBehaviour
// {
//     void Start()
//     {
//         CreateBackButton();
//     }

//     void CreateBackButton()
//     {
//         // Create Canvas
//         GameObject canvasObj = new GameObject("AutoUICanvas");
//         Canvas canvas = canvasObj.AddComponent<Canvas>();
//         canvas.renderMode = RenderMode.ScreenSpaceOverlay;
//         canvasObj.AddComponent<CanvasScaler>();
//         canvasObj.AddComponent<GraphicRaycaster>();

//         // OPTIONAL: Bring canvas UI on top
//         canvas.sortingOrder = 100;

//         // Create Button GameObject
//         GameObject buttonObj = new GameObject("BackButton");
//         buttonObj.transform.SetParent(canvas.transform);

//         // Add transparent image (required for Button to detect clicks)
//         Image image = buttonObj.AddComponent<Image>();
//         image.color = new Color(0, 0, 0, 0); // Transparent background

//         Button button = buttonObj.AddComponent<Button>();
//         button.onClick.AddListener(OnBackButtonClicked);

//         // Create Text (arrow) as child
//         GameObject textObj = new GameObject("Text");
//         textObj.transform.SetParent(buttonObj.transform);

//         Text text = textObj.AddComponent<Text>();
//         text.text = "←";
//         text.font = Resources.GetBuiltinResource<Font>("Arial.ttf");
//         text.fontSize = 72;
//         text.color = Color.black; // Just a black arrow
//         text.alignment = TextAnchor.MiddleCenter;

//         // RectTransform for Button
//         RectTransform btnRect = buttonObj.GetComponent<RectTransform>();
//         btnRect.anchorMin = new Vector2(0, 1); // Top-left corner
//         btnRect.anchorMax = new Vector2(0, 1);
//         btnRect.pivot = new Vector2(0, 1);
//         btnRect.anchoredPosition = new Vector2(20, -60); // ⬅️ moved 60 px down from top
//         btnRect.sizeDelta = new Vector2(120, 120); // Square touch area

//         // RectTransform for Text (arrow)
//         RectTransform textRect = textObj.GetComponent<RectTransform>();
//         textRect.anchorMin = Vector2.zero;
//         textRect.anchorMax = Vector2.one;
//         textRect.offsetMin = Vector2.zero;
//         textRect.offsetMax = Vector2.zero;
//     }

//     void OnBackButtonClicked()
//     {
//     #if UNITY_ANDROID
//         using (AndroidJavaClass unityPlayer = new AndroidJavaClass("com.unity3d.player.UnityPlayer"))
//         {
//             AndroidJavaObject currentActivity = unityPlayer.GetStatic<AndroidJavaObject>("currentActivity");

//             // ✅ Set result so Android can catch it
//             currentActivity.Call("setResult", -1); // RESULT_OK = -1

//             // ✅ Close Unity
//             currentActivity.Call("finish");
//         }
//     #else
//         Application.Quit();
//     #endif
//     }
// }

using UnityEngine;

public class BackButtonHandler : MonoBehaviour
{
    void Start()
    {
        // Debug.Log("🟢 BackButtonHandler is active");
    }

    public void Update()
    {
        if (Input.GetKeyDown(KeyCode.Escape))
        {
            Debug.Log("🔴 Back button pressed");
            Application.Quit();
        }
    }
}
