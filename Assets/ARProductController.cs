// //most important second part
using UnityEngine;

public class ARProductController : MonoBehaviour
{
    public GameObject cap;
    public GameObject sunglasses;

    public Material blueMat;
    public Material blackMat;
    public Material redMat;
    public Material greyMat;

    private GameObject currentModel;

    private int colorIndex = 0;
    private readonly string[] colorCycle = { "red", "blue", "black", "grey" };

    void Start()
    {
        Debug.Log("ARProductController started");
        string category = GetCategoryFromAndroid();
        Debug.Log("Received category: " + category);
        ShowModel(category);
    }

    void Update()
    {
#if UNITY_ANDROID && !UNITY_EDITOR
        if (Input.GetKeyDown(KeyCode.Escape))
        {
            Debug.Log("Back button pressed - closing Unity activity");
            using (AndroidJavaClass unityPlayer = new AndroidJavaClass("com.unity3d.player.UnityPlayer"))
            {
                AndroidJavaObject activity = unityPlayer.GetStatic<AndroidJavaObject>("currentActivity");
                activity.Call("finish");
            }
        }

        // Tap to cycle color
        if (Input.touchCount > 0 && Input.GetTouch(0).phase == TouchPhase.Began)
        {
            CycleColor();
        }
#endif

#if UNITY_EDITOR
        // For testing in Editor with mouse click
        if (Input.GetMouseButtonDown(0))
        {
            CycleColor();
        }
#endif
    }

    void CycleColor()
    {
        string color = colorCycle[colorIndex];
        Debug.Log("Tapped! Changing to color: " + color);
        ChangeColor(color);
        colorIndex = (colorIndex + 1) % colorCycle.Length; // loop back to first color
    }

    void ShowModel(string category)
    {
        category = category?.ToLower() ?? "";

        if (category == "caps" || category == "cap")
        {
            cap.SetActive(true);
            sunglasses.SetActive(false);
            currentModel = cap;
        }
        else
        {
            cap.SetActive(false);
            sunglasses.SetActive(true);
            currentModel = sunglasses;
        }
    }

    string GetCategoryFromAndroid()
    {
#if UNITY_ANDROID && !UNITY_EDITOR
        try
        {
            using (AndroidJavaClass unityPlayer = new AndroidJavaClass("com.unity3d.player.UnityPlayer"))
            {
                AndroidJavaObject activity = unityPlayer.GetStatic<AndroidJavaObject>("currentActivity");
                AndroidJavaObject intent = activity.Call<AndroidJavaObject>("getIntent");
                return intent.Call<string>("getStringExtra", "category") ?? "sunglasses";
            }
        }
        catch (System.Exception ex)
        {
            Debug.LogError("Exception getting category: " + ex);
            return "sunglasses";
        }
#else
        return "sunglasses";
#endif
    }

    public void SetColorFromAndroid(string colorName)
    {
        Debug.Log("Color received from Android: " + colorName);
        ChangeColor(colorName);
    }

    void ChangeColor(string colorName)
    {
        if (currentModel == null)
        {
            Debug.LogWarning("No active model to apply color");
            return;
        }

        Material selectedMaterial = null;

        switch (colorName.ToLower())
        {
            case "blue": selectedMaterial = blueMat; break;
            case "black": selectedMaterial = blackMat; break;
            case "red": selectedMaterial = redMat; break;
            case "grey": selectedMaterial = greyMat; break;
            default:
                Debug.LogWarning("Unknown color: " + colorName);
                return;
        }

        Renderer renderer = currentModel.GetComponentInChildren<Renderer>();
        if (renderer != null)
        {
            renderer.material = selectedMaterial;
        }
        else
        {
            Debug.LogWarning("No renderer found in current model");
        }
    }
}






// using UnityEngine;

// public class ARProductController : MonoBehaviour
// {
//     public GameObject cap;
//     public GameObject sunglasses;

//     public Material blueMat;
//     public Material blackMat;
//     public Material redMat;
//     public Material greyMat;

//     private GameObject currentModel;

//     private int colorIndex = 0;
//     private readonly string[] colorCycle = { "red", "blue", "black", "grey" };

//     void Start()
//     {
//         Debug.Log("ARProductController started");
//         string category = GetCategoryFromAndroid();
//         Debug.Log("Received category: " + category);
//         ShowModel(category);
//     }

//     void Update()
//     {
// #if UNITY_ANDROID && !UNITY_EDITOR
//         if (Input.GetKeyDown(KeyCode.Escape))
//         {
//             Debug.Log("Back button pressed - closing Unity activity");
//             using (AndroidJavaClass unityPlayer = new AndroidJavaClass("com.unity3d.player.UnityPlayer"))
//             {
//                 AndroidJavaObject activity = unityPlayer.GetStatic<AndroidJavaObject>("currentActivity");
//                 activity.Call("finish");
//             }
//         }

//         if (Input.touchCount > 0 && Input.GetTouch(0).phase == TouchPhase.Began)
//         {
//             CycleColor();
//         }
// #endif

// #if UNITY_EDITOR
//         if (Input.GetMouseButtonDown(0))
//         {
//             CycleColor();
//         }
// #endif
//     }

//     void CycleColor()
//     {
//         string color = colorCycle[colorIndex];
//         Debug.Log("Tapped! Changing to color: " + color);
//         ChangeColor(color);
//         colorIndex = (colorIndex + 1) % colorCycle.Length;
//     }

//     void ShowModel(string category)
//     {
//         category = category?.ToLower() ?? "";

//         if (category == "caps" || category == "cap")
//         {
//             cap.SetActive(true);
//             sunglasses.SetActive(false);
//             currentModel = cap;
//         }
//         else
//         {
//             cap.SetActive(false);
//             sunglasses.SetActive(true);
//             currentModel = sunglasses;
//         }
//     }

//     string GetCategoryFromAndroid()
//     {
// #if UNITY_ANDROID && !UNITY_EDITOR
//         try
//         {
//             using (AndroidJavaClass unityPlayer = new AndroidJavaClass("com.unity3d.player.UnityPlayer"))
//             {
//                 AndroidJavaObject activity = unityPlayer.GetStatic<AndroidJavaObject>("currentActivity");
//                 AndroidJavaObject intent = activity.Call<AndroidJavaObject>("getIntent");
//                 return intent.Call<string>("getStringExtra", "category") ?? "sunglasses";
//             }
//         }
//         catch (System.Exception ex)
//         {
//             Debug.LogError("Exception getting category: " + ex);
//             return "sunglasses";
//         }
// #else
//         return "sunglasses";
// #endif
//     }

//     public void SetColorFromAndroid(string colorName)
//     {
//         Debug.Log("Color received from Android: " + colorName);
//         ChangeColor(colorName);
//     }

//     void ChangeColor(string colorName)
//     {
//         if (currentModel == null)
//         {
//             Debug.LogWarning("No active model to apply color");
//             return;
//         }

//         Material selectedMaterial = null;

//         switch (colorName.ToLower())
//         {
//             case "blue": selectedMaterial = blueMat; break;
//             case "black": selectedMaterial = blackMat; break;
//             case "red": selectedMaterial = redMat; break;
//             case "grey": selectedMaterial = greyMat; break;
//             default:
//                 Debug.LogWarning("Unknown color: " + colorName);
//                 return;
//         }

//         Renderer renderer = currentModel.GetComponentInChildren<Renderer>();
//         if (renderer == null)
//         {
//             Debug.LogWarning("No renderer found in current model");
//             return;
//         }

//         Material[] materials = renderer.materials;

//         for (int i = 0; i < materials.Length; i++)
//         {
//             if (currentModel == cap || IsFrameMaterialName(materials[i].name))
//             {
//                 materials[i].CopyPropertiesFromMaterial(selectedMaterial);
//                 Debug.Log("Updated material at index " + i + " (" + materials[i].name + ")");
//             }
//         }

//         renderer.materials = materials;
//     }

//     bool IsFrameMaterialName(string matName)
//     {
//         matName = matName.ToLower();
//         return matName.Contains("011") || matName.Contains("013") || matName.Contains("014");
//     }
// }
