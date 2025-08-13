using UnityEngine;

public class ProductColorChanger : MonoBehaviour
{
    public Renderer targetRenderer;

    public Material redMaterial;
    public Material blueMaterial;
    public Material greyMaterial;

    public void SetRed()
    {
        Debug.Log("Red clicked!");
        targetRenderer.material = redMaterial;
    }

    public void SetBlue()
    {
        targetRenderer.material = blueMaterial;
    }

    public void SetGrey()
    {
        targetRenderer.material = greyMaterial;
    }
}

