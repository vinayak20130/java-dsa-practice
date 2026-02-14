using System.Collections;
using System.Collections.Generic;
using UnityEngine;
using Vuforia;

public class script : MonoBehaviour
{
    public GameObject cube;
    public VirtualButtonBehaviour vb;
    public bool CubeActive = false;
    // Start is called before the first frame update
    void Start()
    {
        vb.RegisterOnButtonPressed(onButtonPressed);
        vb.RegisterOnButtonReleased(onButtonReleased);
        if (CubeActive)
        {
            cube.SetActive(true);
        }
        else if (!CubeActive)
        {
            cube.SetActive(false);
        }

    }


    // Update is called once per frame
    public void onButtonPressed(VirtualButtonBehaviour vb)
    {
        if (!CubeActive)
        {

            CubeActive = true;
        }
        else if (CubeActive)
        {

            CubeActive = false;
        }
    }
    public void onButtonReleased(VirtualButtonBehaviour vb)
    {
    }
    void Update()
    {
        if (CubeActive)
        {
            cube.SetActive(true);
        }
        else if (!CubeActive)
        {
            cube.SetActive(false);
        }
    }
}